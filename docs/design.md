# Design

Dooplex has a modern design: dark, artwork-led, with thin glass controls and backgrounds tinted by
the focused poster.

## Colour

| Token (`ui/theme/Color.kt`) | Value | Use |
| --- | --- | --- |
| `Canvas` | `#101012` | Page background, icon background |
| `Panel` | `#1C1C1F` | Card placeholders, panels |
| `Foreground` | `#F5F5F7` | Text |
| `Muted` | `#B7B7BE` | Secondary text |
| `Accent` | `#E1E3E8` | The wordmark, highlights |

The sign-in and start screens use a four-corner gradient (`CornerGround`, `CornerColors.Welcome`):
warm grey `#4A4640` top left, charcoal `#18181A` top right, umber `#5E3E24`
bottom right, ash `#42424A` bottom left. It is drawn from a 32 × 18 px bitmap stretched to the
screen, which is cheaper than drawing a full-screen gradient.

Library and Home pages wash the background with three colours taken from the focused poster
(`extractMovieAtmosphere`), cross-fading over 300 ms
([performance-decisions.md](performance-decisions.md)).

## Glass, without blur

Controls imitate glass without a live blur, which this GPU cannot afford (`Glass.kt`):

- **The tab track and account bubble** (`glassTrack`): a dark translucent scrim, black 20% at the
  top to 36% at the bottom, and a 1 px rim, white 14%, brightening to 28% along the top edge and
  fading round the corners.
- **Buttons** (`CinemaButton`): a grey gradient (`ControlTop` to `ControlBottom`) with a 22% rim.
- The current tab sits on a white 14% plate; the focused one gets a light pill (`#F7FAFC`) with dark
  ink (`#08080A`).

## The top bar

The bar holds, from the left: the account, then a glass track with Home, the Movies and TV Shows
libraries (named after the library), a bookmark icon for Watchlist and a magnifier for Search. Icon
tabs are square and use the same light pill as text tabs.

One layout on every page: a 5% safe margin at the sides and top (96 px and
54 px on a 1920 × 1080 screen), with sizes scaled by `screenWidthDp / 1920`. The account bubble sits
at the left margin and the tab track is centred on the screen, never on the page content.

Each page draws its own copy, so the copies must line up. Home gives the bar the full width. Grid
pages put it in their header and widen it back to the full screen with `Modifier.bleed` (the Movies
grid stops short of the alphabet rail). Before this (fixed 2026-10-27) the bar jumped about 21 dp
sideways when switching between Home and Movies.

## Library header

Movies and TV Shows put a row of quiet text tabs under the bar (`TextTab`): one per library when the
server has more than one of that kind, then Sort and Unwatched on the right. Text at rest, a plate
when selected, the light pill when focused. There is no on-screen back button; the remote's Back
goes back.

Sort opens a glass dropdown right under its tab (which stays lit while open): a "Sort by" label and
one row per order (Title, Date added, Release date, Rating, Date viewed, Plays), the current one
checked with its direction on the right. Choosing it again flips the direction. There is no random
order: big libraries load page by page, and a random order would differ on every page.

## Search

Search has its own keyboard (`SearchKeyboard`): a–z and 0–9 in a 6-wide grid with Space, Delete
and Clear, on the left, with results on the right. The system keyboard never opens; on the Zidoo it
was slow with a remote, covered the results, and popped up as soon as the field had focus. A real
keyboard, or a remote with letter keys, still types straight into the query. The top bar stays fixed
above Search and Watchlist, so moving up to it never leaves it pressed against the screen edge.

## Account menu and messages

The account sits at the left of the top bar (Left from the Home tab): a round picture (the Plex
account's avatar, or its initial) that grows into a light pill with the account name while focused,
the same light as a focused tab, so it is obvious where focus is.
Selecting it opens a small glass panel under it (`AccountMenu.kt`): **Switch profile** when the Plex
Home has more than one person, **Switch server** (with the
current server's name), a divider, then **Sign out**, which asks once more because linking again
means scanning the sign-in code. Rows light up like the focused tab (`Glass.Light` with dark ink).

**Switch profile** opens "Who's watching?" (`ProfilePicker.kt`) with focus on someone other than the
current person, so between two people switching is OK three times from the account. A profile with a
PIN shows a number pad; the fourth digit submits, and a remote's number keys work too. Dooplex
starts as whoever watched last, without asking for the PIN again.

Holding OK on a poster or episode, or pressing the remote's Menu key, opens the title's menu
(`ItemMenu.kt`) beside the card, on its right unless there is no room: **Media info** for movies
and episodes, **Mark as watched** or **unwatched**, **Remove from Continue Watching** on that Home
shelf, and **Add to** or **Remove from watchlist** for movies and shows. The page dims around the
card while the menu is open. A card that leaves Continue
Watching first hands focus to its neighbour. Menus ignore the
held OK that opened them, so letting go never chooses a row. Media info is a scrolling glass panel
(`MediaInfo.kt`); Up and Down scroll it and Back closes it.

Home has no error area, so failures there (such as no video player installed) appear as a short
message at the bottom (`MessageToast`) and clear after 6 s. Library pages show errors in their
header instead.

## Motion

| What | Motion |
| --- | --- |
| Home page and library grids, up and down | Spring, damping 1, stiffness 170 |
| Home shelves, sideways | Compose's default bring-into-view motion |
| Tab capsule | Spring, damping 1: stiffness 240 to move, 300 to fade |
| Buttons | Spring, damping 1, stiffness 320; focused buttons grow to 1.07× with a 10 dp shadow |
| Poster cards | Grow to 1.08× (episodes 1.05×) in 180 ms; plx-native's top highlight and top-left lit rim, plus a glow in the poster's most vivid colour, fade in over 160 ms (`FocusLight.kt`); other titles dim to 70% |
| Title menu | Springs in from the card's side (scale 0.9 → 1, slight overshoot) while the page around the card dims to 55% in 180 ms (`MenuScrim`) |
| New artwork | Fades in over 220 ms; artwork already in memory appears at once |
| Page changes | Page dips out in 70 ms, changes while hidden, fades in over 140 ms once drawn; the top bar stays (`PageDip`) |

Critically damped springs (damping 1) never overshoot, and a new key press retargets them while
keeping their speed.

## Wordmark and icon

- **Wordmark:** "DOOPLEX" in Roboto Bold, uppercase, widely spaced (30 sp with 7 sp tracking on
  the start screen). Roboto is the box's system font, so nothing extra is bundled. The owner likes
  this wordmark as it is; keep it.
- **App icon:** two overlapping glowing amber discs with a play triangle, as an adaptive icon
  (`mipmap-anydpi-v26`) with an opaque foreground on `#101012`. It was made with an AI image
  generator; check that generator's terms before the first public release.
- **TV banner:** still to do. Android TV launchers want a 640 × 360 px banner with the symbol and
  the wordmark; the manifest currently reuses the square icon.
