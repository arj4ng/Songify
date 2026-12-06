<div align="center">

# 🎵 Songify

### Native Android Music Application

<p>
<img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white"/>
<img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white"/>
<img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white"/>
<img src="https://img.shields.io/badge/Material_3-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white"/>
</p>

<p>
<img src="https://img.shields.io/badge/Architecture-MVVM--inspired-555555?style=flat-square"/>
<img src="https://img.shields.io/badge/State-StateFlow-555555?style=flat-square"/>
<img src="https://img.shields.io/badge/Min_SDK-24-555555?style=flat-square"/>
<img src="https://img.shields.io/badge/Version-1.0-555555?style=flat-square"/>
</p>

A modern music application prototype exploring reactive state management, type-safe navigation and native Android UI development.

<a href="#features">Features</a> •
<a href="#architecture">Architecture</a> •
<a href="#technology-stack">Technology</a> •
<a href="#getting-started">Getting Started</a>

</div>

---

## Overview

Songify is a native Android music application prototype developed using Kotlin, Jetpack Compose and Material Design 3.

The project combines a dynamic music library, search functionality, user profiles and a music player interface with reactive state management and structured navigation.

## Features

<table>
<tr>
<td width="50%" valign="top">
<h3>🎵 Music Library</h3>
<ul>
<li>Dynamic song collection</li>
<li>List and grid layouts</li>
<li>Song metadata and artwork</li>
<li>Context menus and song removal</li>
<li>Reactive library updates</li>
</ul>
</td>
<td width="50%" valign="top">
<h3>🔍 Music Discovery</h3>
<ul>
<li>Interactive search field</li>
<li>Filtered song results</li>
<li>Music categories</li>
<li>Dedicated discovery screen</li>
</ul>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<h3>🎧 Player Interface</h3>
<ul>
<li>Full-screen player</li>
<li>Album artwork and metadata</li>
<li>Playback control interface</li>
<li>Progress slider</li>
<li>Integrated mini player</li>
</ul>
</td>
<td width="50%" valign="top">
<h3>👤 User Experience</h3>
<ul>
<li>Personal profile screen</li>
<li>Music statistics</li>
<li>Favorite genres</li>
<li>Bottom navigation</li>
<li>Light and dark themes</li>
</ul>
</td>
</tr>
</table>

## Application Screens

| Screen | Description |
| :--- | :--- |
| **Home** | Music library with list and grid layouts |
| **Search** | Categories and filtered song results |
| **Player** | Full-screen player interface and controls |
| **Profile** | User information, statistics and favorite genres |

## Architecture

Songify follows an MVVM-inspired structure separating application data, UI state, navigation and presentation.

```mermaid
flowchart TD
    A[DataSource] --> B[MusicViewModel]
    C[Song Model] --> A
    B --> D[StateFlow]
    D --> E[Compose UI]
    F[PlayViewModel] --> E
    G[Navigation Compose] --> E
    E --> H[Material 3 Theme]
```

### Data Modeling

The dedicated Song model contains an identifier, title, artist, album, duration, genre and cover artwork.

### Reactive State Management

MusicViewModel exposes the song collection through StateFlow. Changes to the collection automatically update the Compose interface.

PlayViewModel separates player-related state from the music library.

### Navigation

Navigation Compose and Kotlin Serialization provide structured, type-safe navigation between application screens.

## Technology Stack

| Technology | Purpose |
| :--- | :--- |
| Kotlin | Primary programming language |
| Jetpack Compose | Declarative native UI |
| Material 3 | Design system and theming |
| ViewModel | UI state management |
| StateFlow | Reactive state observation |
| Navigation Compose | Screen navigation |
| Kotlin Serialization | Type-safe navigation routes |
| LazyColumn | Efficient list rendering |
| LazyVerticalGrid | Efficient grid rendering |
| Gradle Kotlin DSL | Build management |

## Project Structure

```text
app/src/main/
├── java/de/syntax_institut/musicapp/
│   ├── MainActivity.kt
│   ├── data/
│   │   ├── DataSource.kt
│   │   └── Song.kt
│   └── ui/
│       ├── MusicViewModel.kt
│       ├── PlayViewModel.kt
│       ├── navigation/
│       │   └── AppStart.kt
│       ├── screens/
│       │   ├── PlayScreen.kt
│       │   ├── SearchScreen.kt
│       │   └── ProfileScreen.kt
│       ├── components/
│       │   └── SongListComponents.kt
│       └── theme/
│           ├── Color.kt
│           ├── Theme.kt
│           └── Type.kt
└── res/
    ├── drawable/
    ├── values/
    └── mipmap/
```

## Android Development Portfolio

| Project | Technical Focus |
| :--- | :--- |
| [Social Media UI Component Catalog](https://github.com/arj4ng/SocialMedia-UIcomponentCatalog) | Reusable UI components |
| [Social Media Android](https://github.com/arj4ng/SocialMedia-Android) | Screen composition |
| **Songify** | Reactive state, data modeling and navigation |

## Getting Started

### Requirements

- Android Studio
- Android SDK 35
- JDK 21 recommended
- Android 7.0 or newer

### Installation

```bash
git clone https://github.com/arj4ng/Songify.git
cd Songify
```

Open the project in Android Studio, synchronize Gradle and run it on an emulator or physical Android device.

### Build

```bash
./gradlew assembleDebug
```

### Android Configuration

| Configuration | Value |
| :--- | :--- |
| Minimum SDK | API 24 |
| Target SDK | API 34 |
| Compile SDK | API 35 |
| JVM Target | Java 11 |
| Version | 1.0 |

## Project Scope

Developed as part of my Android application development training at Syntax Institut.

Songify uses local sample music data and focuses on native Android development, reactive state management and music-oriented user interfaces. It is an educational prototype rather than a commercial music streaming service.

Sample music metadata and artwork belong to their respective rights holders.

---

<div align="center">

### Author

**Arjang Khademi**

Software Developer · UI/UX Design · Creative Technology

<a href="https://github.com/arj4ng">
<img src="https://img.shields.io/badge/GitHub-arj4ng-181717?style=for-the-badge&logo=github&logoColor=white"/>
</a>

<br/><br/>

<sub>Built with Kotlin and Jetpack Compose.</sub>

</div>
