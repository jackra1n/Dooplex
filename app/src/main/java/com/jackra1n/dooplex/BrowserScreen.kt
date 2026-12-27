package com.jackra1n.dooplex

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.SaveableStateHolder
import androidx.compose.ui.graphics.ImageBitmap
import com.jackra1n.dooplex.details.MediaInfoDialog
import com.jackra1n.dooplex.diagnostics.Analytics
import com.jackra1n.dooplex.home.HomeScreen
import com.jackra1n.dooplex.library.CollectionScreen
import com.jackra1n.dooplex.library.ShowPage
import com.jackra1n.dooplex.plex.PlexBrowseItem
import com.jackra1n.dooplex.search.SearchScreen
import com.jackra1n.dooplex.ui.CollectionNavigationBar
import com.jackra1n.dooplex.ui.ItemMenu
import com.jackra1n.dooplex.ui.MenuScrim
import com.jackra1n.dooplex.ui.LocalItemMenu
import com.jackra1n.dooplex.ui.MessageToast
import com.jackra1n.dooplex.watchlist.LocalWatchlist
import com.jackra1n.dooplex.watchlist.WatchlistScreen

/** The current tab of a connected server, under the shared top bar. */
@Composable
internal fun BrowserScreen(
    browser: Browser,
    destinations: SaveableStateHolder,
    blocked: Boolean,
    error: String?,
    accountName: String,
    accountAvatar: ImageBitmap?,
    onPlay: (PlexBrowseItem, Boolean) -> Unit,
    onSwitchProfile: (() -> Unit)?,
    onSwitchServer: () -> Unit,
    onSignOut: () -> Unit,
    onLeave: () -> Unit,
    onDismissError: () -> Unit,
) {
    val tab = browser.tab
    val focus = browser.focus
    val owner = "${browser.profileId}:${browser.server.id}"
    val collection = when (tab) {
        "movie" -> browser.movies
        "show" -> browser.shows
        else -> null
    }
    val page = browser.page.takeIf { collection != null }
    val route = when {
        page != null -> "show:${page.show.ratingKey}"
        collection != null -> "library:${collection.library.key}"
        else -> tab
    }
    val screen = when {
        tab == "home" -> if (browser.home.selectedMovie != null) "home/details" else "home"
        page != null -> if (page.details.movie != null) "show/episode" else "show/page"
        collection != null -> "library/$tab" + if (collection.selectedMovie != null) "/details" else ""
        else -> tab
    }
    LaunchedEffect(screen) {
        Analytics.screen = screen
        Analytics.mark("screen:$screen")
        Analytics.event("screen")
    }
    val navigation: @Composable () -> Unit = {
        CollectionNavigationBar(
            accountName = accountName,
            accountAvatar = accountAvatar,
            serverName = browser.server.name,
            activeType = tab,
            movieTitle = browser.label("movie"),
            showTitle = browser.label("show"),
            focus = focus,
            enabled = !blocked && browser.movies?.selectedMovie == null && browser.home.selectedMovie == null &&
                browser.search?.details?.movie == null && browser.watchlist.details.movie == null,
            onHome = browser::showHome,
            onMovies = { browser.selectCollection("movie") },
            onShows = { browser.selectCollection("show") },
            onWatchlist = { browser.openPage("watchlist") },
            onSearch = { browser.openPage("search") },
            onDown = { focus.enterHeader(route) },
            onSwitchProfile = onSwitchProfile,
            onSwitchServer = onSwitchServer,
            onSignOut = onSignOut,
        )
    }
    val search = browser.search
    CompositionLocalProvider(LocalWatchlist provides browser.watchlist, LocalItemMenu provides browser::openMenu) {
        when {
            tab == "search" && search != null -> SearchScreen(
                state = search, posters = browser.posters, serverName = browser.server.name, navigation = navigation,
                focus = focus, enabled = !blocked,
                onPlay = onPlay, onOpen = browser::openFromHome, onBack = browser::goHome,
            )
            tab == "watchlist" -> WatchlistScreen(
                state = browser.watchlist, posters = browser.posters, serverName = browser.server.name, navigation = navigation,
                focus = focus, enabled = !blocked,
                onPlay = onPlay, onOpen = browser::openFromHome, onBack = browser::goHome,
            )
            tab == "home" -> key(browser.home) {
                destinations.SaveableStateProvider("$owner:home:${browser.homeEpoch}") {
                    HomeScreen(
                        state = browser.home,
                        posters = browser.posters,
                        navigation = navigation,
                        focus = focus,
                        enabled = !blocked,
                        onPlay = onPlay,
                        onOpen = browser::openFromHome,
                        onBack = onLeave,
                        onReady = {
                            browser.homeReady = true
                            Analytics.event("ready", "what" to "home")
                        },
                    )
                }
            }
            page != null -> key(page) {
                ShowPage(state = page, posters = browser.posters, enabled = !blocked, onBack = browser::back, onPlay = onPlay)
            }
            collection != null -> key(collection) {
                destinations.SaveableStateProvider("$owner:$tab:${collection.library.key}") {
                    CollectionScreen(
                        state = collection,
                        posters = browser.posters,
                        navigation = navigation,
                        focus = focus,
                        libraries = remember(browser.libraries, tab) { browser.libraries.filter { it.type == tab } },
                        onLibrary = browser::selectHeaderLibrary,
                        playbackRunning = blocked,
                        error = error,
                        onBack = browser::goHome,
                        onPlay = onPlay,
                        onOpenShow = browser::openShow,
                    )
                }
            }
        }
    }
    MenuScrim(browser.menu?.anchor ?: browser.menuAnchor, visible = browser.menu != null)
    browser.menu?.let { request ->
        val item = request.item
        ItemMenu(
            request = request,
            watchlisted = browser.watchlist.contains(item.guid)
                .takeIf { item.guid.startsWith("plex://") && (item.type == "movie" || item.type == "show") },
            onDismiss = browser::closeMenu,
            onMediaInfo = { browser.showMediaInfo(item) },
            onWatched = { browser.setWatched(item, it) },
            onWatchlist = { browser.toggleWatchlist(item) },
            onRemoveFromContinueWatching = { browser.removeFromContinueWatching(item) },
        )
    }
    browser.mediaInfo?.let { MediaInfoDialog(it, browser::closeMediaInfo) }
    // Only a library's header shows errors; anywhere else, failures (starting playback) show briefly.
    if (collection == null || page != null || collection.selectedMovie != null) error?.let { MessageToast(it, onDismissError) }
    browser.message?.let { MessageToast(it) { browser.message = null } }
}
