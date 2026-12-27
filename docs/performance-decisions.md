# Performance decisions

The Zidoo's GPU and slow CPU cores make every first-time draw expensive, so Dooplex avoids doing
work inside a frame that could happen before it: upload textures early, build screens once, render
backgrounds off the main thread. Numbers are from the box; how they were taken is in
[measuring-performance.md](measuring-performance.md).

## Posters are regular bitmaps uploaded ahead of time, not hardware bitmaps

**Decision (2026-10-26):** `PosterRepository.toGpu` calls `Bitmap.prepareToDraw()` on the decoded
bitmap, which lets the RenderThread upload the texture between frames.

**Why:** a `HARDWARE` bitmap is already in graphics memory, but the GPU still imports it the first
time a frame draws it, inside that frame. Same build, A/B:

| | Hardware bitmaps | Regular bitmaps |
| --- | --- | --- |
| First tab switches after a start | ~4 frames with `cmd` 60–80 ms | 0 slow frames |
| Movies grid, held D-pad (`--cold memory`) | 1.8% dropped | 0.1% dropped (even while downloading) |
| Home rows | 0% dropped | 0% dropped |

An earlier Home A/B pointed the other way (hardware 0 slow frames, regular 23). That run changed the
flag mid-session, which cleared the poster memory, so the regular-bitmap side started colder.

**Cost:** each poster now has a CPU copy next to its texture; see the memory entry in
[known-issues.md](known-issues.md).

## Our own Text, and no tv-material Surface

**Decision (2026-10-27):** screens use `ui/Text.kt` (Compose's `BasicText` with tv-material's theme
defaults), and the app's root is a plain background box, not tv-material's `Surface`.

**Why:** updating tv-material from 1.0.0-alpha07 to 1.1.0 made the Movies grid drop frames. An A/B
of the two APKs, installed in turn on the box, gave 0.0–0.3% dropped before and 0.7–2.1% after. In
1.1, tv-material's `Text` renders every text into its own offscreen layer
(`CompositingStrategy.Offscreen`), and each poster card has two. The root `Surface` also draws a
full-screen glow pass on API 28 and newer, even with no glow. With both replaced: 0.0–0.1% dropped.

**Compose 1.12 (BOM 2026.09.00, same day):** an A/B against Compose 1.10.4 showed no visible
difference: the same dropped frames on Home, the Movies grid and tab switches, about 13% fewer
frames drawn for the same Home test, and a heavier (but hidden) rebuild behind the start screen. Its
source still releases layers of unplaced nodes, skips them in focus search, runs `onEnter` for
focus requests and defaults TV scrolling to the 30% pivot, so every workaround here still applies.

**Lesson:** a library update is a performance change. Benchmark it as an A/B before keeping it
([measuring-performance.md](measuring-performance.md)), and read the source of anything every frame
goes through.

## Screens are rebuilt on every tab switch

**Decision (2026-10-27):** only the current screen is composed. Each tab switch rebuilds it, which
costs a 40–100 ms hitch. The screens' states (loaded titles, scroll position) stay in memory, so
nothing is fetched again.

**Why:** keeping Home, Movies and TV Shows composed and hidden made repeat switches free of slow
frames, but added about 100 MB of memory (PSS 125 → 227 MB in the session after it landed) and the
most fragile code in the app: hidden screens parked above the window, focus blocked from entering
them, shared focus targets attached only in the visible copy. The first Movies visit still
stuttered anyway. Not worth it on a box where Android may kill us while the player runs.

Simpler variants failed: not placing a hidden screen releases its layers, so showing it again
re-records every card (33–64 ms, no better than rebuilding); alpha 0 in place lets focus search pick
the hidden screen's cards.

## The rebuild frame carries only what the first frame shows

Changes of 2026-11-13, from reading the code. None is measured on its own. With the whole branch
the tab switches dropped as many frames as before, within the run-to-run swing, and the worst
rebuild frames went from 95–136 ms to 64–98 ms (2026-11-14,
[measuring-performance.md](measuring-performance.md)):

- **The alphabet rail waits.** It is invisible until focus reaches the right edge, yet its 27 or
  so buttons were composed with the grid. `CollectionScreen` now mounts it two frames after the
  page dip has faded in, or at once when it is needed (`railMounted`); focus requests for a rail
  that is not there yet go through `railRestorePending`.
- **A poster already in memory starts no coroutine.** Every card used to launch one to load its
  artwork and one for the reveal, and the reveal ran its 220 ms animation from 1 to 1 on every
  frame. Both effects in `MovieArtwork.kt` are now composed only for artwork that is not there yet.
- **Focus recomposes no card.** `FocusLight` holds the focus state and its two animations, started
  from `onFocusChanged`; the scale, glow and sheen read them while drawing, the z-order while
  placing (`focusRaise`) and the title colour through a `ColorProducer`. Before, each card ran two
  `animateFloatAsState` coroutines from its first composition, and every focus move recomposed
  the card it left and the card it reached.

## Page changes dip instead of cutting

**Decision (2026-10-27):** every page change runs through `PageDip`: the page fades out in 70 ms,
the change applies while it is hidden, and the new page fades in over 140 ms after its first frame
is drawn, so the 40–100 ms rebuild happens out of sight. Copied from plx-native's page transition.

Everything on a page except the top bar wears `Modifier.pageFade()`, so the bar stays solid. It
uses `CompositingStrategy.ModulateAlpha`, never an offscreen layer, which is expensive on this GPU.
Anything new on a page needs it too, or it will pop while the rest fades.

## A tab switch is not a busy action

`Browser.selectLibrary` switches immediately and saves the choice in the background. It used
to run as a `runAction`, which set `state.busy`: every screen's `enabled` flipped off and on, so
every poster card on two screens recomposed twice per switch. A failed save only forgets the choice
for the next start.

## The background wash renders off the main thread

`MovieBackdrop` draws its colour wash once at 1/8 of the screen size on `Dispatchers.Default`,
caches the last 24, and stretches the bitmap. Before, the wash was drawn on the main thread on every
change: 461 renders averaging about 4.4 ms in one session, and a 60–100 ms hitch every time the Home
hero changed. It now costs 5–8 ms, off the main thread.

A change draws one wash, not two (2026-11-13, not measured on its own). The image under the fade used to
be rendered again as a "blend" even when no fade was running: the same picture as the current
wash, but its colours came back from `lerp` slightly different, so it missed the cache and then
filled a slot nobody would ask for again. Now only a fade interrupted halfway draws its blend,
and blends are not cached, so all 24 slots hold washes that can be revisited.

## The start screen hides the first layout

`MainActivity` keeps `StartScreen` over everything until Home reports ready: rows loaded, the hero
shown and the first row's posters in memory (at most 1.5 s), or 6 s at the latest. Keys are
swallowed while it shows. The libraries are also built and drawn once underneath it. A short
loading screen reads better than a page that visibly assembles itself.

## Things that measured as free, so the looks stay

A/B tested on 2026-10-26 with experiment flags, then the flags were removed:

- Rounded clipping of poster cards, their border and panel background.
- The poster title and subtitle text. (Text was about 40% of a screen's first build, 731 → 412 ms
  over budget across 8 switches.)
- The hero image's offscreen fade mask (`CompositingStrategy.Offscreen` with `DstIn`), while the
  hero stood still. A swap was never part of that test; the mask is now drawn into the bitmap
  (next section).
- The background wash itself.

## The hero's shading is part of its bitmap

**Decision (2026-11-13, from reading the code; not measured on its own):** `heroPicture`
(`HomeScreen.kt`) draws the side shading and the bottom fade into a copy of the hero's art once,
off the main thread, before the title changes. `HeroArt` then cross-fades plain bitmaps by drawing
each with an alpha.

**Why:** the shading used to be drawn over the art in an offscreen layer, inside a `Crossfade`
that puts each picture in an alpha layer of its own. Standing still that is one cached full-screen
texture, which is why it measured as free. During the 500 ms swap it was two new full-screen
layers, each composited through a second one, every frame. Compare the `hero:swap` slow frames
before and after.

**Cost:** one more 1280 × 720 bitmap (3.7 MB) per hero on screen, next to the unshaded one in the
poster cache that the details page also uses.

## The focus glow is gradients, not blur

The focused card's glow is drawn like a CSS box shadow: a gradient strip along each side and a
radial gradient at each corner, all with the same eased falloff, tinted with the poster's most vivid
colour from the palette the wash already extracts. Android 11 has no `RenderEffect` blur, and a
blurred bitmap would have to be made per card size on the CPU. An earlier version drew six fading
rings, whose steps showed. Only the focused card draws it: eight rectangles.

## No live blur for "liquid glass"

Real backdrop blur would need an extra full-screen GPU pass every frame on a GPU that is already
the bottleneck. Decision (2026-10): approximate it with a dark translucent scrim and a hairline rim
lit from the top ([design.md](design.md)).

## Scrolling motion

Rows move with one retargetable critically damped spring (stiffness 170) that keeps its velocity
when a new key arrives, instead of starting a new animation per key. Lazy lists prefetch with `LazyLayoutCacheWindow` so the next rows are composed in idle time.
Details are in [focus-and-scrolling.md](focus-and-scrolling.md).

## The baseline profile covers all of Dooplex

**Decision (2026-12-27):** `app/src/main/baseline-prof.txt` marks every Dooplex class and method as
hot. Before, the packaged profile only held the libraries' own rules.

**Why:** ProfileInstaller hands the profile to Android after the first launch, so idle-time dexopt can
compile our code without first learning what is hot. It does nothing for the first launch after an
install. The gain on the box is not measured yet, nor is whether the box runs that dexopt at all; see
the fresh-install pitfall in [measuring-performance.md](measuring-performance.md).
