# Finans

Finans is an Android application built with Kotlin and Jetpack Compose.  
The project uses a single-module setup (`:app`) and Jetpack Navigation Compose for in-app navigation.

## Requirements

- Android Studio: Android Studio (latest stable)
- JDK: JDK 17 recommended
- Gradle: 8.11.1 (Gradle Wrapper)
- Android Gradle Plugin (AGP): 8.10.1
- Kotlin: 2.0.21
- Android SDK:
  - compileSdk: 35
  - minSdk: 24
  - targetSdk: 35

## App Info

- App name: Finans (`app/src/main/res/values/strings.xml`)
- ApplicationId / namespace: `studio.digiti.finans`
- Version:
  - versionCode: 1
  - versionName: 1.0.0

## Tech Stack

- Language: Kotlin
- UI: Jetpack Compose (Material 3 + Compose BOM)
- Navigation: `androidx.navigation:navigation-compose`
- Lifecycle:
  - `lifecycle-runtime-ktx`
  - `lifecycle-runtime-compose`
- Testing:
  - JUnit4
  - AndroidX Test (JUnit Ext)
  - Espresso
  - Compose UI Test

## Project Structure

This repository contains a single Android application module.

### Root structure

```text
Finans/
├─ app/
├─ gradle/
├─ gradlew
├─ gradlew.bat
├─ settings.gradle.kts
├─ build.gradle.kts
└─ README.md
```

### :app module

```text
app/
├─ src/
│  ├─ main/
│  │  ├─ java/studio/digiti/finans/
│  │  │  ├─ MainActivity.kt
│  │  │  ├─ app/
│  │  │  ├─ app/feature/
│  │  │  ├─ core/
│  │  │  └─ shared/
│  │  ├─ res/
│  │  └─ AndroidManifest.xml
│  ├─ test/
│  └─ androidTest/
├─ build.gradle.kts
└─ proguard-rules.pro
```

## Local Setup

### 1) Clone the repository

```bash
git clone https://github.com/jacopo-esposito-digiti-studio/finans.git
cd Finans
```

### 2) Configure Android SDK

Ensure that `local.properties` contains a valid SDK path:

```text
sdk.dir=/path/to/Android/Sdk
```

### 3) Sync Gradle

```bash
./gradlew tasks
```

## Run

### Run from Android Studio

1. Open the project in Android Studio.
2. Select a connected device or emulator.
3. Click Run.

### Build from CLI

```bash
./gradlew :app:assembleDebug
```

```bash
./gradlew :app:installDebug
```

## Testing & Quality

```bash
./gradlew :app:testDebugUnitTest
```

```bash
./gradlew :app:connectedDebugAndroidTest
```

```bash
./gradlew :app:lintDebug
```

## Build & Release

```bash
./gradlew :app:assembleRelease
```

Product flavors: Standard debug/release build types.

## Troubleshooting

- Gradle sync fails with SDK error  
  Ensure Android SDK is installed and `sdk.dir` in `local.properties` is correct.

- JDK compatibility issues  
  Use JDK 17 for Gradle/AGP compatibility.

- Compose compilation errors  
  Use the Gradle Wrapper (`./gradlew`) and a compatible Android Studio version.

- Installation on device fails

```bash
adb devices
```

## License

No LICENSE file is included in this repository.