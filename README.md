# Monk Mode Launcher

A minimalist Android launcher designed to reduce distractions and encourage deep focus.

## Features

* App Search
* Pin / Unpin Apps
* Hide / Unhide Apps
* Focus Mode
* Custom Focus Timer
* Allow Selected Apps During Focus
* Blocked App Protection
* Focus Session Statistics
* Minimal Black & Gray UI
* Offline First Design

## Screenshots

### Home Screen

![home.jpeg](screenshots/home.jpeg)

### Focus Mode

![focus.jpeg](screenshots/focus.jpeg)

### Focus Completion

![completed.jpeg](screenshots/completed.jpeg)

### Statistics

![stats.jpeg](screenshots/stats.jpeg)

## Built With

* Kotlin
* Jetpack Compose
* Android SDK
* SharedPreferences

## Project Structure

data/

* AppInfo.kt

storage/

* AppPreferences.kt
* FocusManager.kt
* StatsManager.kt

ui/

* LauncherScreen.kt
* HeaderSection.kt
* AppList.kt
* AppOptionsDialog.kt
* HiddenAppsDialog.kt
* FocusDialog.kt
* CustomTimerDialog.kt
* BlockedAppDialog.kt
* StatsDialog.kt
* FocusCompletedDialog.kt

## Future Improvements

* Daily Focus Statistics
* Focus Streak Tracking
* Better Analytics
* Custom Themes
* Default Launcher Support

## Author

Harsh Choubey