# Tyuebx Birthday Widget

Android home-screen widget for Android 8.0+ (API 26+), styled with a Minecraft-inspired green theme.

## Build
The GitHub Actions workflow `.github/workflows/build-android-widget.yml` builds a debug APK and uploads it as an artifact.

## Install
Download `app-debug.apk` from the workflow run's Artifacts section, install it, then long-press the home screen and add **Tyuebx Birthday Widget** from the Widgets list.

The default birthday date is September 15. The widget refreshes through Android's widget update schedule and a 15-minute WorkManager task; Android may delay background updates to save battery.
