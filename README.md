# Nihongo Breakdown - Android App

An Android application for analyzing Japanese sentences with structured breakdowns including translation, word-by-word explanations, grammar notes, kanji details, and politeness levels.

## 📱 Overview

Nihongo Breakdown is an educational Android app that helps learners understand Japanese sentences in depth. Built with modern Android development practices, it provides textbook-style explanations similar to *Irodori* or *Minna no Nihongo*.

## ✨ Features

- **Sentence Analysis**: Input any Japanese sentence for detailed breakdown
- **Translation**: Natural English/Indonesian interpretation
- **Word Breakdown**: Vocabulary with readings and meanings
- **Grammar Explanation**: Particles, verb forms, and politeness levels
- **Kanji Details**: Character meanings, onyomi, and kunyomi readings
- **Politeness Level Detection**: Casual / Polite / Keigo classification

## 🏗️ Architecture

This app follows **Clean Architecture** principles with MVVM pattern:

```
UI Layer (Jetpack Compose)
    ↓
ViewModel
    ↓
UseCase (Domain Logic)
    ↓
Repository
    ↓
API Client (Retrofit)
```

### Architecture Layers

- **UI**: Jetpack Compose screens and components
- **ViewModel**: State management and UI logic
- **UseCase**: Business logic orchestration
- **Repository**: Data source abstraction
- **API Client**: Backend communication via Retrofit

## 🛠️ Tech Stack

### Core
- **Language**: Kotlin 2.0.21
- **Min SDK**: 28 (Android 9.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

### UI Framework
- **Jetpack Compose**: Modern declarative UI
- **Material 3**: Material Design components
- **Material Icons Extended**: Comprehensive icon set

### Architecture Components
- **Lifecycle Runtime KTX**: 2.6.1
- **Activity Compose**: 1.8.0
- **Compose BOM**: 2024.09.00

### Dependency Injection
- **Hilt**: 2.51.1 (Dagger-based DI)

### Networking
- **Retrofit**: 2.9.0
- **Gson Converter**: 2.9.0

### Build Tools
- **Android Gradle Plugin**: 8.13.1
- **Kotlin Compose Plugin**: 2.0.21

## 📦 Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/id/jabbar/nihongo/
│   │   │   ├── ui/                    # Compose screens & components
│   │   │   ├── viewmodel/             # ViewModels
│   │   │   ├── domain/                # UseCases
│   │   │   ├── data/
│   │   │   │   ├── api/               # Retrofit services
│   │   │   │   ├── model/             # Data models
│   │   │   │   └── repository/        # Repository implementations
│   │   │   └── di/                    # Hilt modules
│   │   └── AndroidManifest.xml
│   ├── androidTest/                   # Instrumented tests
│   └── test/                          # Unit tests
└── build.gradle.kts
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 8 or higher
- Android SDK with API Level 34

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/jabbar-app/gdg-nihongo-android.git
   cd gdg-nihongo-android/android
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the `android` folder
   - Wait for Gradle sync to complete

3. **Configure Backend URL** (if needed)
   - Update the base URL in the Retrofit configuration
   - Default: Points to Cloud Run backend

4. **Build the project**
   ```bash
   ./gradlew build
   ```

5. **Run on device/emulator**
   - Connect an Android device or start an emulator
   - Click "Run" in Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

## 🧪 Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests
```bash
./gradlew connectedAndroidTest
```

## 📝 Data Models

### Request
```kotlin
data class AnalyzeRequest(
    val sentence: String
)
```

### Response
```kotlin
data class AnalyzeResponse(
    val translation: String,
    val words: List<WordItem>,
    val grammar: String,
    val kanji: List<KanjiItem>,
    val politeness: String
)

data class WordItem(
    val word: String,
    val reading: String,
    val meaning: String
)

data class KanjiItem(
    val kanji: String,
    val meaning: String,
    val onyomi: String?,
    val kunyomi: String?
)
```

## 🎨 UI Components

### Main Screen
- **Input Section**: TextField for Japanese sentence input
- **Action Button**: Analyze button with loading state
- **Result Cards**:
  - Translation Card
  - Words Breakdown Card
  - Grammar Explanation Card
  - Kanji Details Card
  - Politeness Level Card

## 🔗 API Integration

The app communicates with a Cloud Run backend that processes requests using Vertex AI:

**Endpoint**: `POST /analyze`

**Request Body**:
```json
{
  "sentence": "仕事を始めます"
}
```

**Response**:
```json
{
  "translation": "I will start work.",
  "words": [
    {"word": "仕事", "reading": "しごと", "meaning": "work"},
    {"word": "を", "reading": "を", "meaning": "object marker"},
    {"word": "始めます", "reading": "はじめます", "meaning": "to start"}
  ],
  "grammar": "Verb (ます-form) used for polite statements.",
  "kanji": [
    {"kanji": "仕", "meaning": "to serve", "onyomi": "シ", "kunyomi": null},
    {"kanji": "事", "meaning": "thing", "onyomi": "ジ", "kunyomi": null},
    {"kanji": "始", "meaning": "begin", "onyomi": "シ", "kunyomi": "はじ"}
  ],
  "politeness": "polite (丁寧語)"
}
```

## 🔧 Configuration

### Gradle Properties
Located in `gradle.properties`:
- JVM configuration
- Android build settings
- Kotlin compiler options

### ProGuard Rules
Custom ProGuard rules for release builds in `proguard-rules.pro`

## 📱 App Configuration

- **Application ID**: `id.jabbar.nihongo`
- **Version Code**: 1
- **Version Name**: 1.0

## 🤝 Contributing

This project is designed for workshop participants. When contributing:

1. Follow the existing architecture patterns
2. Write clean, idiomatic Kotlin code
3. Add appropriate comments for learning purposes
4. Test your changes thoroughly
5. Follow Material Design guidelines

## 📄 License

This project is part of the GDG workshop series.

## 👥 Authors

- **Jabbar** - Initial work and workshop design

## 🙏 Acknowledgments

- GDG Community
- Vertex AI for language analysis
- Android Jetpack Compose team
- Japanese language learning community

## 📚 Related Documentation

- [MVP Specification](../docs/nihongo_breakdown_mvp.md)
- [Android Specification](../docs/nihongo_breakdown_android_spec.md)
- [Backend Specification](../docs/nihongo_breakdown_backend_spec.md)
- [Backend README](../backend/README.md)

## 🐛 Known Issues

- MVP focuses on single sentence analysis only
- No offline support in current version
- No audio pronunciation feature yet

## 🗺️ Roadmap

Future enhancements may include:
- Audio pronunciation
- Multiple sentence handling
- Offline mode with local database
- User accounts and history
- Advanced grammar explanations
- N5-N1 JLPT level indicators

## 📞 Support

For issues and questions:
- Open an issue on GitHub
- Contact the workshop organizers
- Join the GDG community discussions

---

**Built with ❤️ for Japanese language learners**
