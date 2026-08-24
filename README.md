# Mood Tracker App (Android)

A simple wellness app that helps users track how they feel each day. Users select a mood (Happy, Good, OK, Sad, Angry), choose a date, and optionally add a note. 
Entries are saved locally using SQLite. The app also includes a history view and basic mood statistics.

## Tech Stack
- Java
- Android Studio
- SQLite (local storage)
- RecyclerView
- XML layouts (ConstraintLayout)

## Features
- Select one of 5 moods and save an entry with date + optional note
- Persist mood entries locally with SQLite
- View all saved entries in a RecyclerView list (history screen)
- Delete entries from history
- Statistics screen showing weekly and monthly mood counts
- Splash screen on launch

## Screenshots
_Add screenshots here (recommended: splash, main, history, stats)._

## How to Run
1. Clone the repository
2. Open the project in **Android Studio**
3. Let Gradle sync finish
4. Run on an emulator or a physical Android device

## Project Structure (high level)
- `MainActivity` — mood entry screen (mood selection + date + note)
- `mood_history` — history list screen (RecyclerView)
- `MainActivity2` — statistics screen (week/month counts)
- `MoodDBHelper` — SQLite database helper

- ![Demo](Mood-Tracker-AndroidApp/mood_tracker_demo.gif)
