# Habit Tracker

A simple and intuitive Android application designed to help users build and maintain healthy habits through daily tracking and streak monitoring.

## 🚀 Features

- **Habit Management**: Easily add and delete habits you want to track.
- **Streak Tracking**: Automatically calculates and displays your current streak for each habit.
- **Daily Check-ins**: Simple one-tap interface to mark a habit as completed for the day.
- **Clean UI**: Built with modern Material 3 design principles for a smooth user experience.

## 🛠️ Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Architecture**: MVVM (Model-View-ViewModel) with a focus on Clean Architecture (Domain, Data, and Presentation layers).
- **Asynchronous Programming**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html).
- **Dependency Injection**: Simple Service Locator pattern.
- **Time Management**: Java Time API / Kotlinx Datetime.
- **Design System**: Material Design 3.

## 🏗️ Project Structure

The project is organized into three main layers:

1.  **Domain**: Contains the core business logic and entities (`Habit`).
2.  **Data**: Handles data persistence and repository implementations.
3.  **Presentation**: Manages the UI state and Composable functions (`MainActivity`, `HabitViewModel`).

## 📸 Getting Started

To run the project, clone the repository and open it in the latest version of **Android Studio**.

```bash
git clone https://github.com/[your-username]/HabitTracker.git
```

Ensure you have the Android SDK installed and an emulator or physical device ready for testing.
