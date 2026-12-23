package com.jackra1n.dooplex.setup

import android.view.KeyEvent as AndroidKeyEvent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.LocalTextStyle
import com.jackra1n.dooplex.plex.PlexHomeUser
import com.jackra1n.dooplex.ui.AccountPicture
import com.jackra1n.dooplex.ui.CinemaButton
import com.jackra1n.dooplex.ui.Glass
import com.jackra1n.dooplex.ui.KeyCap
import com.jackra1n.dooplex.ui.Text
import com.jackra1n.dooplex.ui.theme.CinemaColors

/** Focus starts on someone other than the current person, so with two people switching is one press. */
@Composable
internal fun ProfilePicker(
    state: PlexBrowserState,
    users: List<PlexHomeUser>,
    currentUserId: String?,
    avatars: Map<String, ImageBitmap>,
    firstAction: FocusRequester,
    onProfile: (PlexHomeUser) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier,
) {
    val first = users.firstOrNull { it.id != currentUserId } ?: users.firstOrNull()
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("Who’s watching?", color = CinemaColors.Foreground, fontSize = 34.sp, fontWeight = FontWeight.SemiBold)
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(28.dp)) {
            users.forEach { user ->
                ProfileCard(
                    user = user,
                    avatar = avatars[user.avatarUrl],
                    current = user.id == currentUserId,
                    modifier = if (user == first) Modifier.focusRequester(firstAction) else Modifier,
                    onClick = { onProfile(user) },
                )
            }
        }
        StatusLine(state.error, if (state.busy) "One moment…" else "")
        if (users.isEmpty() && !state.busy) CinemaButton(onClick = onRetry, modifier = Modifier.focusRequester(firstAction)) {
            Text("Try again", fontSize = 16.sp)
        }
    }
}

@Composable
private fun ProfileCard(user: PlexHomeUser, avatar: ImageBitmap?, current: Boolean, modifier: Modifier, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (focused) 1.08f else 1f, spring(dampingRatio = 1f, stiffness = 320f), label = "profile focus")
    Column(
        modifier.width(148.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .onFocusChanged { focused = it.isFocused }
            .clickable(
                interactionSource = remember { MutableInteractionSource() }, indication = null,
                role = Role.Button, onClick = onClick,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(Modifier.border(3.dp, if (focused) Glass.Light else Color.Transparent, CircleShape).padding(7.dp)) {
            AccountPicture(user.name, avatar, 104.dp, LocalTextStyle.current.copy(fontSize = 40.sp))
        }
        Text(user.name, color = if (focused) CinemaColors.Foreground else CinemaColors.Muted, fontSize = 19.sp,
            fontWeight = FontWeight.Medium, textAlign = TextAlign.Center, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(if (current) "Current" else if (user.hasPin) "PIN" else "", color = CinemaColors.Muted, fontSize = 14.sp, maxLines = 1)
    }
}

/** Plex Home PINs have four digits, so the fourth one submits. A remote's number keys work too. */
@Composable
internal fun ProfilePin(
    user: PlexHomeUser,
    avatar: ImageBitmap?,
    busy: Boolean,
    error: String?,
    firstKey: FocusRequester,
    onPin: (String) -> Unit,
    modifier: Modifier,
) {
    var pin by remember(user) { mutableStateOf("") }
    LaunchedEffect(busy) { if (!busy) pin = "" }

    fun add(digit: Char) {
        if (busy || pin.length == PIN_LENGTH) return
        pin += digit
        if (pin.length == PIN_LENGTH) onPin(pin)
    }

    fun delete() {
        if (!busy) pin = pin.dropLast(1)
    }

    Row(
        modifier.onPreviewKeyEvent { event ->
            if (event.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
            val native = event.nativeKeyEvent
            val typed = native.unicodeChar.toChar()
            when {
                native.keyCode == AndroidKeyEvent.KEYCODE_DEL -> delete()
                typed in '0'..'9' -> add(typed)
                else -> return@onPreviewKeyEvent false
            }
            true
        },
        horizontalArrangement = Arrangement.spacedBy(72.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.width(340.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AccountPicture(user.name, avatar, 104.dp, LocalTextStyle.current.copy(fontSize = 40.sp))
            Text("Enter the PIN for ${user.name}", color = CinemaColors.Foreground, fontSize = 24.sp, lineHeight = 31.sp,
                fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(
                Modifier.padding(vertical = 6.dp).semantics { contentDescription = "${pin.length} of $PIN_LENGTH digits" },
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                repeat(PIN_LENGTH) { index ->
                    Box(Modifier.size(16.dp).background(if (index < pin.length) Glass.Light else Glass.Plate, CircleShape))
                }
            }
            StatusLine(error, if (busy) "Checking…" else "")
        }
        Column(verticalArrangement = Arrangement.spacedBy(KEY_GAP)) {
            ('1'..'9').chunked(3).forEach { digits ->
                Row(horizontalArrangement = Arrangement.spacedBy(KEY_GAP)) {
                    digits.forEach { digit ->
                        KeyCap("$digit", KEY_SIZE, modifier = if (digit == '1') Modifier.focusRequester(firstKey) else Modifier) { add(digit) }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(KEY_GAP)) {
                Spacer(Modifier.size(KEY_SIZE))
                KeyCap("0", KEY_SIZE) { add('0') }
                KeyCap("Delete", KEY_SIZE, onClick = ::delete)
            }
        }
    }
}

@Composable
private fun StatusLine(error: String?, status: String) {
    Text(error ?: status, color = if (error != null) CinemaColors.Error else CinemaColors.Muted, fontSize = 16.sp, lineHeight = 23.sp,
        textAlign = TextAlign.Center, modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite })
}

private const val PIN_LENGTH = 4
private val KEY_SIZE = 68.dp
private val KEY_GAP = 8.dp
