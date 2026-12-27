# Releases

Release by merging the release pull request; never tag or edit `version.txt` by hand.
[release-please](https://github.com/googleapis/release-please) keeps that pull request open on
`main`, collecting conventional commits into `CHANGELOG.md` and the next version. Merging it
tags the release (`0.1.0`, no `v`) as a draft, and `.github/workflows/release.yml` builds the APK,
attaches it as `dooplex-<version>.apk` and only then publishes the release. If the build
or upload fails, the draft stays hidden: re-run the failed job, or run the workflow by hand with the draft's tag. A
release that is already published is never changed.

`dooplex-<version>-mapping.txt.gz` next to the APK turns that version's crash reports back into file
names and line numbers (see [dev-workflow.md](dev-workflow.md)).

Run the workflow by hand (Actions → release → Run workflow) without a tag to test the signed build
without a release: it keeps the APK as the run's `dooplex` artifact.

## Versions

- `version.txt` is the one source; `app/build.gradle.kts` reads it for `versionName` and turns
  `major.minor.patch` into `versionCode` as `major * 1000000 + minor * 1000 + patch`, so every
  release installs over the previous one.
- Before 1.0, a `feat:` bumps the minor version and a `fix:` the patch (`bump-minor-pre-major`).
- Config: `.github/release-please/config.json` and `manifest.json`, based on czkawka-web's.
  The changelog lists only `feat:`, `fix:` and `perf:` commits (2026-12-27), because the rest means
  nothing to someone installing the app.

## Signing

Release APKs are signed with the release key, development builds (`mise run build` / `upload`)
with this PC's Android debug key. Android only installs an update signed with the same key as the
installed app, so switching a box between the two needs an uninstall first.

- The key is `~/.android/dooplex-release.jks` (alias `dooplex`), its password is in
  `~/.android/dooplex-release.password`. **Back both up**: without them no release can update an
  existing install.
- The workflow reads them from the repository secrets `SIGNING_KEYSTORE` (the keystore as base64)
  and `SIGNING_PASSWORD`, and passes them to `mise run build` as `SIGNING_KEYSTORE` and
  `SIGNING_PASSWORD`.
- To sign locally with it:
  `SIGNING_KEYSTORE=~/.android/dooplex-release.jks SIGNING_PASSWORD="$(cat ~/.android/dooplex-release.password)" mise run build`.
- release-please runs with `RELEASE_PLEASE_TOKEN`, a personal access token, as in czkawka-web.
  Unlike the workflow's own token, its pull requests and tags can start other workflows.
- `.github/workflows/ci.yml` runs `mise run build` with a throwaway debug key on every pull request,
  including the release one, so a broken build shows up before the release. Pushes to `main` are not
  built.
