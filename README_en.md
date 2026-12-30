# Handball Referee (Wear OS)

This app is used for counting goals and stopping time on a Wear OS watch.

## Features (Wear OS App)

* **Start screen**: Quick start via "New Game" or team configuration.
* **Jersey color customization**: Individual jersey colors for home and guest teams.
* **Precise timing**: Start and stop game time by tapping the time display.
* **Time Correction**: Long pressing the stopped stopwatch opens a correction dialog with minutes & seconds pickers (0–90 min).
* **Match State Machine & Phases**:
    * **1st Half**: Configurable half duration (20, 25, 30 minutes, or custom input).
    * **Half-time Break**: Configurable duration (10 minutes, custom, or "Off" for direct transition to 2nd half).
    * **2nd Half**: Automatic or manual transition.
* **2nd Half Display Mode**: Configurable display (0 to 30 min or 30 to 60 min).
* **Last 30-Second Warning**: Distinct vibration alert 30 seconds before the end of the second half (toggleable, default: On).
* **Goal tracking**: Tap to add goal (+1), long press to correct (-1).
* **Haptic feedback**: Short vibration for actions, distinct alarm for the last 30 seconds.
* **Display Mode**: Always-On Display or Ongoing Activity.
* **Localization**: Supports German, English, Danish, Swedish, Norwegian, French, Spanish, Polish, Croatian, and Portuguese.

## Features (Companion App - Smartphone)

* **Device management**: Automatic detection of connected Wear OS watches.
* **Installation Assistant**: Checks whether the Wear OS app is installed on the watch and offers a direct link to the Play Store.
* **Modern Design**: Uses edge-to-edge layout for optimal use of the screen.
* **Dark-Mode Support**: The app automatically adapts to the smartphone's system settings (Light/Dark).
* **Dynamic Color**: Supports Material You (Android 12+) for a harmonious color scheme based on the user's wallpaper.

## Operation (Wear OS)

| Action | Result |
|:---|:---|
| **Tap on time** | Start / Stop the clock |
| **Volume Buttons** | Start / Stop the clock |
| **Long press on time** | Open time correction dialog |
| **Tap on goal half** | Add goal (+1) |
| **Long press on goal half** | Subtract goal (-1) |
| **Menu -> Next Phase** | Switch to half-time break / 2nd half |
| **Menu -> Reset** | Clear everything |

## Unit Tests
```bash
./gradlew test
```
