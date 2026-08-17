# JobApp – Android Job Search Application

A native Android job-search application built with **Kotlin and Jetpack Compose**.

The application retrieves real remote job opportunities from an external API and presents them in a clean Android interface where users can browse available positions and open individual job details.

This project was created to practice modern Android development concepts including **Jetpack Compose, MVVM-style state management, REST API integration, Retrofit, Coroutines, and Navigation Compose**.

## Features

* Browse remote job opportunities
* Load jobs from a real REST API
* View job title, company, and category
* Open individual job details
* Refresh job listings
* Loading state handling
* API error handling
* Login and registration screens
* Navigation between application screens
* Material Design 3 interface

## Tech Stack

### Android

* Kotlin
* Jetpack Compose
* Material 3
* Android SDK

### Architecture & State

* Android ViewModel
* Compose State
* Kotlin Coroutines
* ViewModel Scope

### Networking

* Retrofit
* Gson Converter
* REST API

### Navigation

* Jetpack Navigation Compose

### Development

* Android Studio
* Gradle Kotlin DSL
* Git
* GitHub

## API

The application retrieves job opportunities from the **Remotive Remote Jobs API**.

```text id="i16h3r"
Android Application
        │
        │ Retrofit
        ▼
Remotive Jobs API
        │
        ▼
   JobsResponse
        │
        ▼
    JobViewModel
        │
        ▼
 Jetpack Compose UI
```

The networking layer is implemented using Retrofit and Gson.

The application requests remote job listings from:

```text id="cc2r0y"
https://remotive.com/api/remote-jobs
```

## Application Architecture

The project separates the application into several responsibilities:

```text id="zm5g0w"
app/
└── src/main/java/com/example/jobapp/
    │
    ├── model/
    │   ├── Job.kt
    │   └── JobsApi.kt
    │
    ├── viewmodel/
    │   └── JobViewModel.kt
    │
    └── ui/
        ├── MainActivity.kt
        ├── NavGraph.kt
        ├── JobScreen.kt
        ├── JobDetailScreen.kt
        ├── LoginScreen.kt
        ├── RegisterScreen.kt
        ├── InfoScreen.kt
        └── theme/
```

### Model Layer

The model layer defines the job data structure and Retrofit API service.

`JobsApi` handles communication with the external job API and converts JSON responses into Kotlin objects.

### ViewModel Layer

`JobViewModel` manages the job data and UI state.

It is responsible for:

* Fetching job listings
* Storing job data
* Managing loading state
* Handling API errors
* Refreshing jobs

API calls run asynchronously using Kotlin Coroutines inside `viewModelScope`.

### UI Layer

The user interface is implemented entirely with **Jetpack Compose**.

The job listing screen uses a `LazyColumn` to efficiently display job cards.

Each job card displays:

* Job title
* Company name
* Job category

Selecting a job navigates the user to the corresponding job detail screen.

## Job Loading Flow

```text id="o16mik"
App starts
    ↓
JobViewModel initialized
    ↓
loadJobs()
    ↓
Retrofit API request
    ↓
Remotive API
    ↓
JobsResponse
    ↓
ViewModel updates Compose state
    ↓
UI automatically recomposes
    ↓
Jobs displayed in LazyColumn
```

## UI States

The application handles multiple UI states.

### Loading

A progress indicator is displayed while job data is being retrieved.

### Success

Available jobs are displayed as Material Design cards.

### Error

If the API request fails, an error message is displayed to the user.

### Empty Result

The ViewModel detects when no jobs are returned and displays an appropriate message.

## Navigation

Navigation is implemented using **Navigation Compose**.

The application contains screens for:

* Job listings
* Job details
* Login
* Registration
* Information

For example:

```text id="kun7f2"
Login
   ↓
Job List
   ↓
Job Detail
```

The job ID is passed through the navigation route when opening the job detail screen.

## Getting Started

### Requirements

* Android Studio
* Android SDK
* JDK 11+
* Internet connection for retrieving job data

### Clone the Repository

```bash id="3hbvpu"
git clone https://github.com/Minoovn/Jobapp_kotlin.git
cd Jobapp_kotlin
```

Open the project in **Android Studio**.

Allow Gradle to synchronize the dependencies and then run the application on:

* An Android emulator
* A physical Android device

## Build

On macOS or Linux:

```bash id="l1h2kp"
./gradlew build
```

On Windows:

```bash id="pkbos3"
gradlew.bat build
```

## Key Concepts Practiced

This project provided practical experience with:

* Native Android development
* Kotlin
* Jetpack Compose
* Declarative UI development
* REST API integration
* Retrofit
* JSON parsing with Gson
* Kotlin Coroutines
* ViewModel state management
* Reactive UI updates
* Material Design
* Navigation Compose
* Error and loading-state handling
* Gradle-based Android projects

## Author

### Minou Vahedinezhad

GitHub: [@Minoovn](https://github.com/Minoovn)

Developed as an Android/Kotlin learning project focused on modern native Android development and REST API integration.

## Project Type

**Native Android Development Project — Kotlin & Jetpack Compose**
