# My Notes (Android)

A simple Android notes app built in Java. Write a note, add it to the list, select a note to edit it, and delete the ones you no longer need.

## Features

- Create notes with the **Create** button
- Notes appear in a `ListView`
- Tap a note to load it back into the text box, change it, and press **Save**
- Delete the selected note with **Delete**
- Validation toast when a note is empty

## Screenshots

| Notes list | Editing a note |
|------------|----------------|
| ![Notes](screenshots/notes.png) | ![Edit](screenshots/edit.png) |

## Technologies

- Java
- Android SDK (AppCompat, ListView, ArrayAdapter)
- Gradle (Kotlin DSL)
- Android Studio

## Project Structure

```
AndroidApplication/
├── app/src/main/
│   ├── java/com/example/androidapplication/
│   │   ├── MainActivity.java   # UI logic: create, edit, save, delete
│   │   └── Note.java           # Note model
│   ├── res/layout/activity_main.xml
│   └── AndroidManifest.xml
├── screenshots/
├── build.gradle.kts
└── README.md
```

## How to Run

1. Install [Android Studio](https://developer.android.com/studio).
2. Clone this repository and open the folder in Android Studio.
3. Wait for Gradle to sync (use JDK 21 under Settings → Build Tools → Gradle if you see a JVM version error).
4. Choose an emulator (for example Pixel 8) and click **Run**.

## Note

Notes are stored in memory only, so they are cleared when the app is closed. Saving notes to storage could be a future improvement.

## Author

**Sanele Khoza**
[GitHub](https://github.com/sanelekhoza-dev)