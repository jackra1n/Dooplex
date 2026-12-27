# Changelog

## [0.2.0](https://github.com/jackra1n/Dooplex/compare/0.1.0...0.2.0) (2026-12-27)


### Features

* report the install's compilation state to analytics ([981374c](https://github.com/jackra1n/Dooplex/commit/981374c82a6302ba352919ec47870efd2be5e1fc))
* switch between plex home profiles ([#5](https://github.com/jackra1n/Dooplex/issues/5)) ([51ecf34](https://github.com/jackra1n/Dooplex/commit/51ecf34bf5561a07b9379bcc90b9eb097824aa4d))


### Bug Fixes

* distinguish missing compilation telemetry in benchmarks ([80ea748](https://github.com/jackra1n/Dooplex/commit/80ea748d9781f00de383929c9c7249c6e31264bb))
* hero artwork, benchmark telemetry and alphabet rail ([0c825f8](https://github.com/jackra1n/Dooplex/commit/0c825f86d5bb7452d68ece2a118a0f7e0a6d25dc))
* let a grid row glide finish instead of bring-into-view cutting it ([c55d432](https://github.com/jackra1n/Dooplex/commit/c55d43286e84da26f8a9f4bf9e9784366e4c8df2))
* mount the alphabet rail from its current visibility state ([4b0719d](https://github.com/jackra1n/Dooplex/commit/4b0719d75778e8ab056a219fdb5269903ad0ec7b))
* name the stream after its Plex title so subtitle search finds it ([#7](https://github.com/jackra1n/Dooplex/issues/7)) ([016a3d4](https://github.com/jackra1n/Dooplex/commit/016a3d46261e9103211241f70fd43dc9635f38f1))
* rebuild hero artwork when the viewport changes ([f2978fd](https://github.com/jackra1n/Dooplex/commit/f2978fdc07d00786090fc76b453919954eec4268))
* start a grid glide at speed only when it replaces a running one ([48a3be6](https://github.com/jackra1n/Dooplex/commit/48a3be661a8069fa6be79dd454e2fcce810e7ec3))
* stop home from running out of memory while hidden ([#9](https://github.com/jackra1n/Dooplex/issues/9)) ([29ed202](https://github.com/jackra1n/Dooplex/commit/29ed2024f7865b00478c4e7d1b97f87b9c47b7d9))


### Performance

* bake the hero's shading into its bitmap ([5d822a3](https://github.com/jackra1n/Dooplex/commit/5d822a3b819fd74c3555ee94f3ff9bb7e6f037ea))
* build the alphabet rail after the page has faded in ([c37f0d5](https://github.com/jackra1n/Dooplex/commit/c37f0d599dba8df32fee073b64d84c707e4df3fb))
* decode grid posters at 288 px instead of 384 ([e9613f9](https://github.com/jackra1n/Dooplex/commit/e9613f98480906856fdd27d56454ec637823b7a3))
* draw one wash per background change ([05bd821](https://github.com/jackra1n/Dooplex/commit/05bd821a95a17e436b2d4fe6d6689c91db4f6ef6))
* extract poster colours on the decode thread ([c209251](https://github.com/jackra1n/Dooplex/commit/c209251e87137edd9caf46657e4324bce740f408))
* focus a card without recomposing it ([f67f8ea](https://github.com/jackra1n/Dooplex/commit/f67f8eaf1657baea7a60257281bfefc96d7098d5))
* focus a visible poster with the key press ([3d0d6d9](https://github.com/jackra1n/Dooplex/commit/3d0d6d94048ba1b45ca521a380b7cb6dbbddadc9))
* further improve overall performance and smoothness ([8225a4c](https://github.com/jackra1n/Dooplex/commit/8225a4cb0d8ea7d690782a89f5e68459319dfc53))
* prefetch library grid rows in a cache window ([2d6222b](https://github.com/jackra1n/Dooplex/commit/2d6222bd154ecea80e5499ae6c349fbc1294c7f0))
* run poster workers on low-priority threads ([beb6928](https://github.com/jackra1n/Dooplex/commit/beb6928a5c56340a2c41aaa91513de90c7600522))
* scan the poster disk cache when the repository opens ([a6fa05b](https://github.com/jackra1n/Dooplex/commit/a6fa05bb11d97d6bd41da25456f517b0252b0862))
* start no coroutines for posters already in memory ([79c29e2](https://github.com/jackra1n/Dooplex/commit/79c29e2a7514dd9844bc20f4a1d0e3dff25df8c7))


### Documentation

* note the odex size of a fresh install ([013e0ab](https://github.com/jackra1n/Dooplex/commit/013e0abaa102a41f440229328b91950a9f3dce17))
* record the box A/B of the review branch ([4cf740a](https://github.com/jackra1n/Dooplex/commit/4cf740a9bc4404b69864a8187ac170f0aa913230))

## 0.1.0 (2026-10-29)


### Features

* add a fake plex server that serves the demo library ([f7db964](https://github.com/jackra1n/Dooplex/commit/f7db9645261a2c3d6c46cdd74d9d18ac74e7a00d))
* add a home screen with hero and shelves ([fee3e13](https://github.com/jackra1n/Dooplex/commit/fee3e134b33ac4d0babba9688931f7bda2aac77f))
* add a screenshot task that runs the app on the tv emulator ([11f349a](https://github.com/jackra1n/Dooplex/commit/11f349a05ae6a206a7e9dcda8e532b85c2456b5a))
* add a watchlist button to details and list titles the server lacks ([8539205](https://github.com/jackra1n/Dooplex/commit/85392052d6c4ea61b8ce3e1df7b3c5289c6f868f))
* add an account menu and simpler setup screens ([e732753](https://github.com/jackra1n/Dooplex/commit/e732753f73a0f2800afbecb046af26800cc4ce91))
* add an openly licensed demo library for screenshots ([fb06331](https://github.com/jackra1n/Dooplex/commit/fb063315bf80950024e7ed053e7598fe1bea31b0))
* add card border and text experiment flags ([8d3139f](https://github.com/jackra1n/Dooplex/commit/8d3139f3ef375cd857d893ab13335ec6ef778fcb))
* add cinematic movie details ([3cfe4c6](https://github.com/jackra1n/Dooplex/commit/3cfe4c6cd92c4bbda207a3ac50543f7c00558621))
* add paged cinematic movie browser ([3da65bf](https://github.com/jackra1n/Dooplex/commit/3da65bf989a72023c1933c66e58fd836d079ce63))
* add plex native playback diagnostic ([bd91f8d](https://github.com/jackra1n/Dooplex/commit/bd91f8df921b4e18d8ef52af969ac2af0c844e04))
* add readable phone-linked plex setup ([b27cefa](https://github.com/jackra1n/Dooplex/commit/b27cefa6c2ee9edf5413a77f412b3086c925adcb))
* add search and watchlist ([d00d17f](https://github.com/jackra1n/Dooplex/commit/d00d17f7e37053471ac26abb6ed77ddaa0e5aacd))
* add server-backed movie alphabet jumps ([421bd35](https://github.com/jackra1n/Dooplex/commit/421bd35b55632190dddddc541cafb89806b44993))
* add the app icon ([1bafbce](https://github.com/jackra1n/Dooplex/commit/1bafbce3ca5de0fa1734733283dea6880c0daaf0))
* animate the title menu in and dim the page around its card ([40896ec](https://github.com/jackra1n/Dooplex/commit/40896ecdd7a18343dce28926007ce0d71e826411))
* benchmark cold starts and library grids ([aaba6df](https://github.com/jackra1n/Dooplex/commit/aaba6df96de3cf14ae778265948ae411d8269e29))
* benchmark tab switches ([926e2d9](https://github.com/jackra1n/Dooplex/commit/926e2d93a948acc522a14494f772238aa8dc5c34))
* count dropped frames in analytics ([68c9f24](https://github.com/jackra1n/Dooplex/commit/68c9f24c09f29afd40f34f1a5ae34f36f65a1e02))
* dip the page out and in on page changes, keeping the top bar solid ([dc536a8](https://github.com/jackra1n/Dooplex/commit/dc536a831568854d951db1298f10c8c98d4ad1e6))
* draw the focus glow as smooth gradients ([316f0af](https://github.com/jackra1n/Dooplex/commit/316f0afde7c1642d7c8e918e222c684e4cea2893))
* drop focus into the page when a tab is confirmed ([75fb97b](https://github.com/jackra1n/Dooplex/commit/75fb97b190d7461f2ebc6cd341849ba75c4bd585))
* drop the sort menu below its tab and add more orders ([430f62c](https://github.com/jackra1n/Dooplex/commit/430f62c9cef3e35e852ed454662f1c7d2729d8d8))
* enrich cinematic movie details ([7ee543e](https://github.com/jackra1n/Dooplex/commit/7ee543ee61705d3efca90edea505e6d41fe3aa87))
* fall back to any video player on devices without Zidoo's ([862fb51](https://github.com/jackra1n/Dooplex/commit/862fb51c91db8a135e1f93a726d78f33f34efdc6))
* give the demo library its blender title logos ([f974b8c](https://github.com/jackra1n/Dooplex/commit/f974b8cd8608e92b99c98628ffa40762cb4c0485))
* glide grid rows on a retargetable spring ([3c6ab59](https://github.com/jackra1n/Dooplex/commit/3c6ab59e4427206c7390d46642bf496f27c03405))
* grow the account bubble into a name pill on focus ([08f459a](https://github.com/jackra1n/Dooplex/commit/08f459a5026bcc7ad8345e35f33197418c9ec690))
* include display size in slow frame reports ([39ee837](https://github.com/jackra1n/Dooplex/commit/39ee837ddef80d6c3054f047fdbf172feb8ad3a0))
* land on home and add its tab ([9e97b83](https://github.com/jackra1n/Dooplex/commit/9e97b8319ecebb3bb32f632cfbdfb1cea30d6b24))
* light focused cards with a poster-coloured glow and a shine ([19b7df8](https://github.com/jackra1n/Dooplex/commit/19b7df857e278a0714c93c2b2f6655c03f3e6ba6))
* light up the account pill and share one glass menu ([3e639bd](https://github.com/jackra1n/Dooplex/commit/3e639bd390b65f46502052462341d269216a6adc))
* load episode numbers, show links and the next episode ([adbe76b](https://github.com/jackra1n/Dooplex/commit/adbe76b9664b682e857f94da82c2fb62ea16399c))
* load media info and mark titles watched ([684696e](https://github.com/jackra1n/Dooplex/commit/684696eb6bf8ad030db5812d3c53d53018601b1d))
* load plex home hubs ([3a9caeb](https://github.com/jackra1n/Dooplex/commit/3a9caeb83b014a104d2df3b0dc3db5e8b2df839c))
* make the focused card stand out more ([c937082](https://github.com/jackra1n/Dooplex/commit/c9370822b1fd338b47533a4d9e36aca038e1c2b4))
* measure home, wash and poster timings ([df7bd6a](https://github.com/jackra1n/Dooplex/commit/df7bd6a1b605bc99b6d37cfe697e4a175611bed4))
* open a title menu by holding ok on a poster ([8db7420](https://github.com/jackra1n/Dooplex/commit/8db7420dcc3dd863355246e65c8de508677c8ee5))
* open the title menu beside its card ([c27ce02](https://github.com/jackra1n/Dooplex/commit/c27ce023b65cf361b8b8d20f905426a89d2d3cd8))
* raise the home hero and first shelf ([ad20190](https://github.com/jackra1n/Dooplex/commit/ad20190c63274f98e829d9062aadb88c0982120a))
* record cpu traces from development builds on request ([1de2f2d](https://github.com/jackra1n/Dooplex/commit/1de2f2d92a2c8bdbf00e023ce4b0e73c523e5545))
* record menu and media info events ([07beea1](https://github.com/jackra1n/Dooplex/commit/07beea1dfe2152eb2c757b9e70807a8de041004d))
* redesign start screens around the sign-in qr code ([25cce55](https://github.com/jackra1n/Dooplex/commit/25cce55ce5620cbc8ca6f278ee08cdb383c27e64))
* refine library navigation and detail presentation ([26e391e](https://github.com/jackra1n/Dooplex/commit/26e391ecf9f193be6bde70835475f5a2a35350dd))
* refine movie focus motion and ambient styling ([20ee151](https://github.com/jackra1n/Dooplex/commit/20ee15195639440f66349213a37e775f23150c38))
* remove titles from continue watching ([6757952](https://github.com/jackra1n/Dooplex/commit/6757952e8cd9640567c08d009cf43215cd983005))
* replace season and episode grids with a show page ([6b8ca84](https://github.com/jackra1n/Dooplex/commit/6b8ca84b535013847da87b8d7cda2faa7560f0a6))
* report development crashes to a local receiver ([fecebaa](https://github.com/jackra1n/Dooplex/commit/fecebaa02455afdda1585f7ffba81916e39d1ef1))
* report slow frames from development builds ([e262b28](https://github.com/jackra1n/Dooplex/commit/e262b2867c28f585101dfc33bcd9e52e00e324f5))
* reset caches and screens on request from benchmarks ([5856bec](https://github.com/jackra1n/Dooplex/commit/5856bec48e7a3934fd1c5e879cbf5ef417c6059a))
* restore collections and browse tv shows ([d69d85e](https://github.com/jackra1n/Dooplex/commit/d69d85ef1f3b6b4d376cb5e07a5b92488b7fd51c))
* restyle navigation and controls as glass ([d3efa2d](https://github.com/jackra1n/Dooplex/commit/d3efa2d5443658d91dc2b6b59e9feca4249faf4b))
* return to plx-native's card light and drop the shine ([8c26ba9](https://github.com/jackra1n/Dooplex/commit/8c26ba92eea8b9e21ffb1a26730abfa5dbac65ac))
* search with an in-app keyboard and keep the bar fixed on search and watchlist ([9890cb4](https://github.com/jackra1n/Dooplex/commit/9890cb4a60dbd076ede4ed7bf0dc56ed115d55ea))
* send account requests to a demo server when DOOPLEX_DEMO_URL is set ([dddaf53](https://github.com/jackra1n/Dooplex/commit/dddaf532adba14ec81063b3f3cabfd502a1e000f))
* show a start screen until home is ready ([018ba6b](https://github.com/jackra1n/Dooplex/commit/018ba6b421acbdf9ea031a6b423de9711c777175))
* show libraries as header tabs and drop the back button ([5267aa2](https://github.com/jackra1n/Dooplex/commit/5267aa2710885f7dfa600078aa2c3e4ee8cad7b5))
* show the app version in the account menu ([bd88e91](https://github.com/jackra1n/Dooplex/commit/bd88e91c444c0b7bbfda58908283c3ac750b2076))
* show the Plex account picture ([6e9b579](https://github.com/jackra1n/Dooplex/commit/6e9b579fa22adf31f77a9a7de767cf7ffc0263ec))
* show the watchlist action as a bookmark icon ([7c14864](https://github.com/jackra1n/Dooplex/commit/7c1486438f844e1b951d223ba91fca88977cde60))
* show the worst frames in benchmark reports ([2d902e3](https://github.com/jackra1n/Dooplex/commit/2d902e3f4136bb3ac6dff74de0ebba328031d6c0))
* start plex sign-in automatically with its qr code ([803ef28](https://github.com/jackra1n/Dooplex/commit/803ef28cb5c3809aa5fcc98703bb91cc1e012a9f))
* stream development analytics separately from crash reports ([a92106c](https://github.com/jackra1n/Dooplex/commit/a92106c547db2983936bec3cc35a1b759078e436))
* switch performance experiments remotely and benchmark them ([6208987](https://github.com/jackra1n/Dooplex/commit/6208987fa58eb1afc10c15ba91dd899008f85e90))
* take screenshots with the demo library instead of a real account ([620e2f3](https://github.com/jackra1n/Dooplex/commit/620e2f3c5250f01064c13363ef5b41794444d679))
* time how long cards wait for their posters ([011404f](https://github.com/jackra1n/Dooplex/commit/011404fa93a418c59aa4eb05ab8f01c80e07237b))


### Bug Fixes

* build home rows ahead and stop pivoting shelves sideways ([aee0390](https://github.com/jackra1n/Dooplex/commit/aee03909024d2af003d65c7f76dd9a833aac2837))
* count only drops after busy frames ([47110cb](https://github.com/jackra1n/Dooplex/commit/47110cb1fe49889d1d03aac0fe21b5f300961d30))
* draw the search and watchlist icons at full size ([330ec96](https://github.com/jackra1n/Dooplex/commit/330ec96c07e6e3523921b19c6705811321679af2))
* end a playback session a new screen can no longer receive ([a8ab6ea](https://github.com/jackra1n/Dooplex/commit/a8ab6eac79b3f3d0e4f95273e07de9e5224ca8c4))
* focus movie posters before scrolling finishes ([0eb7d73](https://github.com/jackra1n/Dooplex/commit/0eb7d739281f0cffb4346a017a00e82d7a9aec68))
* keep focus on the details screen instead of the first tab ([73c7ffe](https://github.com/jackra1n/Dooplex/commit/73c7ffecf3182063ee41234fa40a587e980ad132))
* keep kotlin multifile classes together in r8 builds ([944dcf3](https://github.com/jackra1n/Dooplex/commit/944dcf3bc0b2e0f6f780b1bf92c8a0e8ca9ba44e))
* keep reporting playback after a failed poll ([6b32a0a](https://github.com/jackra1n/Dooplex/commit/6b32a0adf341d71db78415bddca4e615241304eb))
* keep the header in view when a tab opens a library ([f70b9c4](https://github.com/jackra1n/Dooplex/commit/f70b9c4b429766fd5242ac675e64d9798d8c3e14))
* keep the newer screen's bench command hook ([1c120c1](https://github.com/jackra1n/Dooplex/commit/1c120c10828aae11a44b193435deb3afcda5b7e0))
* land on the current tab when moving up into the top bar ([e4ad929](https://github.com/jackra1n/Dooplex/commit/e4ad92909ae8792f7c5e36925f0ea7983fbcd53e))
* make movie navigation and ambient colors immediate ([b02ce90](https://github.com/jackra1n/Dooplex/commit/b02ce90173f373b28ca3e3e9e904ae905cdfec22))
* match path-only zidoo playback telemetry ([787dc25](https://github.com/jackra1n/Dooplex/commit/787dc25b22a69a0775e379f09980bb9d55206051))
* match the expired code message to its button ([6194536](https://github.com/jackra1n/Dooplex/commit/6194536e869a82e897553147db0871ddd7f9a8e9))
* nudge the app while waiting for benchmark flags ([0749118](https://github.com/jackra1n/Dooplex/commit/0749118728463b1e969879c45aca8d77589f1e76))
* open a type's first library instead of asking which ([c6cf518](https://github.com/jackra1n/Dooplex/commit/c6cf518ba09558409a5356e2e2ddcd4c540453e8))
* pause the home hero behind details ([061eaaf](https://github.com/jackra1n/Dooplex/commit/061eaaf55e8b41c104ce092fc74e3fe24a47840d))
* place the top bar at the same spot on every page ([b62a638](https://github.com/jackra1n/Dooplex/commit/b62a638f253fc37a02190fd1c49f8c3ef9aec624))
* preserve movie focus and refine screen transitions ([a5fabb9](https://github.com/jackra1n/Dooplex/commit/a5fabb91df3d981e39c84a485ba31faf997d89d8))
* preserve upward movie scroll animations ([8bc731e](https://github.com/jackra1n/Dooplex/commit/8bc731e6f660399c7c8fb8938d1c9a04e52968b8))
* recover incomplete native playback telemetry ([8d45f82](https://github.com/jackra1n/Dooplex/commit/8d45f82a5af033124a35cfa8157f11857151473c))
* refine movie details and tv focus layout ([e6721ed](https://github.com/jackra1n/Dooplex/commit/e6721edf725642b5e6b76309b4b0a2b361a1a70e))
* report the app version to plex ([6688ada](https://github.com/jackra1n/Dooplex/commit/6688adaf858f9904d6ac676feef3ee5db74040b2))
* return focus to search results when details closes ([31c8cc4](https://github.com/jackra1n/Dooplex/commit/31c8cc46f1a6cdb1b5243dc436f91e92a76b18e9))
* reveal complete movie header on up ([1dd67b0](https://github.com/jackra1n/Dooplex/commit/1dd67b0bc5f5867d85855ed403968cdb3ace8553))
* scroll Home back to the hero after a burst of Up presses ([6a205c4](https://github.com/jackra1n/Dooplex/commit/6a205c4209bb269d0febe8c85286d58d20f0d6da))
* scroll movie header with posters ([1bc15b0](https://github.com/jackra1n/Dooplex/commit/1bc15b09c3883f0bf7c7122b729e294786ece15f))
* scroll show page rows only at their edges ([32eda39](https://github.com/jackra1n/Dooplex/commit/32eda398d736c9bd7fc6f149ae27ea83b2fb5648))
* show self time per frame in trace reports ([abab3a4](https://github.com/jackra1n/Dooplex/commit/abab3a49df13f023ce0fe40334d852654c45a31d))
* size navigation tabs to library labels ([bba4436](https://github.com/jackra1n/Dooplex/commit/bba4436cd47dc54c322347a11b737c02fb086184))
* start analytics once per process ([7b0af05](https://github.com/jackra1n/Dooplex/commit/7b0af05d9ab1f4653930a141931ef708d2a691b2))
* start the crash reporter before content providers ([9d34efb](https://github.com/jackra1n/Dooplex/commit/9d34efb2c0ade25d51e0e16638b77de2cbf5791b))


### Performance

* abort cancelled plex requests ([9fe582b](https://github.com/jackra1n/Dooplex/commit/9fe582ba86c7b7e4283b9f89601eaf17b986b721))
* draw kept libraries once behind the start screen ([2f65f65](https://github.com/jackra1n/Dooplex/commit/2f65f6520cdf8307878914a0dcea965849911838))
* draw text without tv-material's offscreen layer ([cd49f44](https://github.com/jackra1n/Dooplex/commit/cd49f44ed7165b08986dee98dde35993f3d64848))
* drop cached posters under memory pressure ([ea1a34c](https://github.com/jackra1n/Dooplex/commit/ea1a34cf54858896dc61050c43950a712b9257c5))
* fetch hosted posters as jpeg ([9923a61](https://github.com/jackra1n/Dooplex/commit/9923a612776ee3c26e35f236393a307d03289fac))
* give the app a plain background instead of tv-material's surface ([c8e3379](https://github.com/jackra1n/Dooplex/commit/c8e33794f16871f61f1ef5dd6b394ca48d8b5af7))
* keep grid cards still when a modal opens ([40f009d](https://github.com/jackra1n/Dooplex/commit/40f009d6bd94130f02cf6827cff3429a3cf5279e))
* keep visited screens alive so tab switches are instant ([1a9b3fb](https://github.com/jackra1n/Dooplex/commit/1a9b3fb1cc20683cb35d35059cea7fca7c928aab))
* load home's hubs together ([0acb99d](https://github.com/jackra1n/Dooplex/commit/0acb99d6f5d342b59496f4dea80d712dc4a3e429))
* load posters while scrolling and fade them in ([74d36bc](https://github.com/jackra1n/Dooplex/commit/74d36bc300b9a37989d78f8bbef12ca4f9f8780f))
* paint the backdrop wash as one small texture ([3cefd7a](https://github.com/jackra1n/Dooplex/commit/3cefd7ac210aed6651e76242c29b29a89e5ecd9c))
* prefetch upcoming movie posters while idle ([d34ad81](https://github.com/jackra1n/Dooplex/commit/d34ad8122d341a61583dc1f4b30cf02b8fab9149))
* race the server's addresses on connect ([caab348](https://github.com/jackra1n/Dooplex/commit/caab3481b4d383078827747d2e41ffe0e11b9310))
* read each cached poster's date once ([d9192b3](https://github.com/jackra1n/Dooplex/commit/d9192b39c25b1bc80d1f33e93549752f500baf00))
* rebuild screens on tab switch instead of keeping them alive ([a2921f5](https://github.com/jackra1n/Dooplex/commit/a2921f5cdb0768e3d0b24f812aa997c164236531))
* recompose a card only when its title changes ([fea7158](https://github.com/jackra1n/Dooplex/commit/fea715894c72661459a338ea9abb616296578c90))
* recompose only the cards a focus move changes ([19f59a5](https://github.com/jackra1n/Dooplex/commit/19f59a591374a6277161fb511b0cf6d1f46e0358))
* render the backdrop wash off the main thread ([9382f77](https://github.com/jackra1n/Dooplex/commit/9382f775e00ab34c2a1747519ac50e229e8a6b40))
* serve newest poster requests first and reuse connections ([a9a3c1f](https://github.com/jackra1n/Dooplex/commit/a9a3c1f64156d4439d1756423d620c7c31e2d987))
* skip invisible card, placeholder and window fills ([cc938aa](https://github.com/jackra1n/Dooplex/commit/cc938aad4c75f4fa385441b70e6d3f8041e05d70))
* switch libraries without a busy action ([d1ac968](https://github.com/jackra1n/Dooplex/commit/d1ac968a30cccdf6d395cc68069a550cb2425cc3))
* upload posters ahead of time instead of using hardware bitmaps ([bc14735](https://github.com/jackra1n/Dooplex/commit/bc14735bb1a55cf69159421a22d1dd4b9e6b431b))
* wait at launch only for a pending crash report ([d19af7f](https://github.com/jackra1n/Dooplex/commit/d19af7f0e1469d108b7b37595c75caa513738e35))


### Refactoring

* drop opt-ins that tv-material 1.1 no longer needs ([8c36d90](https://github.com/jackra1n/Dooplex/commit/8c36d9018d9fc23bf06d6744341fcc5ed8875ca9))
* group source files into feature packages ([600f473](https://github.com/jackra1n/Dooplex/commit/600f473915cd6d0692f95f41d17677e9290be5c8))
* keep Zidoo's player separate from the fallback ([2928586](https://github.com/jackra1n/Dooplex/commit/29285868b794472b2adad9b8b4577338e2eee6ab))
* move browsing a server out of MainActivity into Browser ([b444eb5](https://github.com/jackra1n/Dooplex/commit/b444eb5918761e2166306c057049d1aa1bcf0243))
* remove concluded experiment flags ([83defeb](https://github.com/jackra1n/Dooplex/commit/83defebe280110e3ac3900bd57a9f4f19df820fc))
* share movie and show collection browsing ([ea44959](https://github.com/jackra1n/Dooplex/commit/ea449598e44061412a9794db1318a21778412f64))
* track the current screen as a single tab ([a7cef50](https://github.com/jackra1n/Dooplex/commit/a7cef50f4e8b9fd7b1b315f4b1db0698fefdd028))


### Styles

* cap movie backdrop brightness ([791bfe8](https://github.com/jackra1n/Dooplex/commit/791bfe839bae92f99c058e56e812372d745a83a9))
* lengthen backdrop fade to 300ms ([0eeef6a](https://github.com/jackra1n/Dooplex/commit/0eeef6a82857ac55405393ae4c086e1d5a88a630))
* soften movie backdrop colors ([8362e9d](https://github.com/jackra1n/Dooplex/commit/8362e9d3f74bf4b531781b3e76adc22002adee6f))
* use plx-native's corner ground on start screens ([b8ea697](https://github.com/jackra1n/Dooplex/commit/b8ea6975d68e603724092bcda0aff57cc9e888b6))


### Documentation

* add a faq to the readme ([c04eabb](https://github.com/jackra1n/Dooplex/commit/c04eabb39eba719679d310f53fa3723424e40159))
* add a readme with the credits ([c0f3c99](https://github.com/jackra1n/Dooplex/commit/c0f3c99e66dfdd05edd0b5b5e45f02f004b58c0c))
* add installation steps to the readme ([9333a67](https://github.com/jackra1n/Dooplex/commit/9333a67bf2fd933ef64ac7591468a753823966f4))
* add requirements, privacy and a trademark note to the readme ([18ec581](https://github.com/jackra1n/Dooplex/commit/18ec5810be7c1ef113ba917df1212d482bfa90db))
* collapse the faq answers ([734b0e4](https://github.com/jackra1n/Dooplex/commit/734b0e4f40ba1c6340d447a76cbb006d172e1e5d))
* credit plx-native for the interface ([104ffb0](https://github.com/jackra1n/Dooplex/commit/104ffb0674ce17cd2498b283bba9fc381b24eae0))
* describe page dips and the browser split ([3941af8](https://github.com/jackra1n/Dooplex/commit/3941af8df1364568e6b3891360562a7cbd796ea1))
* describe the anchored menu, continue watching removal and card focus ([dbca4b5](https://github.com/jackra1n/Dooplex/commit/dbca4b5257cde771aad8a5e8b3ac64ffb7a69767))
* describe the card glow and the menu animation ([120c6ce](https://github.com/jackra1n/Dooplex/commit/120c6ce33e40208c208cf2497e6f440f415a8b59))
* describe the ci build ([1921645](https://github.com/jackra1n/Dooplex/commit/1921645510084efbfacc9bf19a24090a708cc616))
* describe the show page ([c266deb](https://github.com/jackra1n/Dooplex/commit/c266debad7234b203d144cc348f5fd378b8425b1))
* describe the title menu ([418235d](https://github.com/jackra1n/Dooplex/commit/418235d3a7f48c926f0eb94de723d102de8ec1cc))
* drop the open source note ([74ddf7e](https://github.com/jackra1n/Dooplex/commit/74ddf7efdad6a5eea2c751a0b377145515425df8))
* drop the requirements and privacy sections ([1d5f3d5](https://github.com/jackra1n/Dooplex/commit/1d5f3d50eec2d80cc964772319880e6429c50f82))
* drop the screenshot credit line from the readme ([89e0364](https://github.com/jackra1n/Dooplex/commit/89e0364ff657ae118544948c0dbb7ddebadd8cab))
* explain why to use dooplex in the readme ([2780380](https://github.com/jackra1n/Dooplex/commit/2780380c17e542599eb3322aa6eb40f0a4916e00))
* keep the docs to what matters for working on dooplex ([71847fe](https://github.com/jackra1n/Dooplex/commit/71847fe044279a7a2030f2f4fe3284c952a0d499))
* name the receiver task in the crash reporter comment ([5965065](https://github.com/jackra1n/Dooplex/commit/596506583a17a2ed1b0b097c49a0a088f19d16de))
* name the test device ([1ff97df](https://github.com/jackra1n/Dooplex/commit/1ff97dfd730f978ab5ac538489f43f32bc3eed3a))
* note the search keyboard and sort menu decisions ([b702622](https://github.com/jackra1n/Dooplex/commit/b702622bddbbedd113d5ddd5d80bfe593bfa19ff))
* record connection racing, request aborts and memory trimming ([1dedac7](https://github.com/jackra1n/Dooplex/commit/1dedac7c6bc38be6b6874daed5194577c71d91de))
* record decisions, workarounds and measurements ([f2de2f7](https://github.com/jackra1n/Dooplex/commit/f2de2f7699e4d6628e8e120d06dc1f6e820aeabe))
* record show page focus and on-deck loading ([8b13568](https://github.com/jackra1n/Dooplex/commit/8b135687c7e68f98aaad9f829a3f3c1bf40813b1))
* record tab switch and memory numbers after the page dip ([4d593a3](https://github.com/jackra1n/Dooplex/commit/4d593a3853e561b487f245b0fa88715aa01998ec))
* record the compose 1.12 comparison ([0ad5706](https://github.com/jackra1n/Dooplex/commit/0ad5706df27c194eb8d9840b0de575852e6e5d2f))
* record the tv-material text regression and how to A/B builds ([a7332be](https://github.com/jackra1n/Dooplex/commit/a7332bef6c6d8bcca0d522f921e6fb9acf672b96))
* record the watchlist actions and the dropped focus rule ([5c2425f](https://github.com/jackra1n/Dooplex/commit/5c2425f8c6678e301b5a67c060f9d0df141065fd))
* record why the emulator crashed and how it was fixed ([ef06fcd](https://github.com/jackra1n/Dooplex/commit/ef06fcd35463f19fb99d9e2f9e4ae4e64d56b599))
* record why the focus glow uses rings ([c4f9602](https://github.com/jackra1n/Dooplex/commit/c4f96020df67ae8bdda60900511129fdb791a09f))
* save screenshots as smaller webp files ([611be58](https://github.com/jackra1n/Dooplex/commit/611be5842e90b91a46c9ece5c8cbab68044b8f2e))
* show the home screen in the readme ([7ec587e](https://github.com/jackra1n/Dooplex/commit/7ec587ec017b4eda60c8dcbeddf543c6af7e48fe))
* show the movies screenshot in the readme ([d162490](https://github.com/jackra1n/Dooplex/commit/d1624909239998361731a13a4accb6feb36fa528))


### Build

* accept the zidoo web installer's 400 reply ([5afb949](https://github.com/jackra1n/Dooplex/commit/5afb949d204a85fc8e24ac41531a01d118644724))
* add mise apk build and upload tasks ([6fdcbeb](https://github.com/jackra1n/Dooplex/commit/6fdcbebca0d478f1adeb63765394060bb43a2277))
* name the apk dooplex.apk ([0b157ff](https://github.com/jackra1n/Dooplex/commit/0b157ffe2d51b26d16ba7cf0405bf2a37c4a5c69))
* read the app version from version.txt ([9852abe](https://github.com/jackra1n/Dooplex/commit/9852abe9fa0210825133a9df7c9fe7c178ca805f))
* reject apks with inaccessible parent classes ([5003954](https://github.com/jackra1n/Dooplex/commit/5003954f8d22d131c2ec541cf74cf9e1671b2ea2))
* sign with SIGNING_KEYSTORE when set ([a4d2694](https://github.com/jackra1n/Dooplex/commit/a4d2694d6178656df40c9fff61a801a6ebaa9b3f))


### CI/CD

* align release-please with czkawka-web and allow manual runs ([9490298](https://github.com/jackra1n/Dooplex/commit/94902989053aaf1b7a433c3dd67b7f78709b7def))
* build every pull request and push to main ([768f571](https://github.com/jackra1n/Dooplex/commit/768f571d61eb84d07957f55a3f2742da2701abe6))
* build only on releases ([40e1a93](https://github.com/jackra1n/Dooplex/commit/40e1a93eb460ec3db2686d309f9f6ed9ed2badfa))
* release with release-please and attach the apk ([9b58ea7](https://github.com/jackra1n/Dooplex/commit/9b58ea7d64d45adeb41ed9d3d431629fab92dba9))
* run release-please with RELEASE_PLEASE_TOKEN ([5d996ab](https://github.com/jackra1n/Dooplex/commit/5d996ab4d78eaf1f80dfdcd433b09532800d4c8f))
* use the latest action versions ([e824ff9](https://github.com/jackra1n/Dooplex/commit/e824ff9f15ba3a740d042943d5ed7bee31c25032))
