# Sahyadri Samrakshane - Forest Sentinel App
## MindMatrix VTU Internship Program - Project #55

### About
Android app for reporting ecological alerts in the Western Ghats region.
Built with Kotlin, CameraX, Firebase Firestore, FusedLocationProvider, and Room DB.

### Features
- Report Forest Fire, Landslide, Illegal Tree Cutting, Wildlife Sighting
- Auto-capture GPS coordinates with photo
- Offline caching with Room DB (reports sync when connected)
- Firebase Firestore dashboard sync
- Nature-friendly UI (Greens/Earth tones)
- Alert Status tracking: Reported → Verified → Team Dispatched
- Eco-education tips for eco-sensitive zones

### Setup Instructions

#### 1. Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- Kotlin 1.9.0
- Java 8

#### 2. Firebase Setup (REQUIRED)
1. Go to https://console.firebase.google.com
2. Create a new project: "sahyadri-samrakshane"
3. Add Android app with package: `com.sahyadri.samrakshane`
4. Download `google-services.json` and replace the placeholder in `app/`
5. Enable Firestore Database in test mode
6. Enable Firebase Storage

#### 3. Open in Android Studio
1. Open Android Studio → File → Open → Select `SahyadriSamrakshane/` folder
2. Wait for Gradle sync to complete
3. Connect Android device or start emulator (API 24+)
4. Run the app

#### 4. Permissions Required
- CAMERA - for photo capture
- ACCESS_FINE_LOCATION - for GPS coordinates
- INTERNET - for Firebase sync

### Architecture
```
app/
├── model/
│   └── Alert.kt          - Data model with Room @Entity
├── data/
│   ├── AlertDao.kt       - Room DAO for local DB operations
│   ├── AppDatabase.kt    - Room database singleton
│   └── AlertRepository.kt - Single source of truth (Room + Firebase)
├── ui/
│   ├── MainActivity.kt           - Home screen
│   ├── ReportAlertActivity.kt    - Camera + GPS + Alert form
│   ├── AlertListActivity.kt      - List of past reports
│   ├── AlertDetailActivity.kt    - Alert details view
│   ├── AlertAdapter.kt           - RecyclerView adapter
│   ├── AlertViewModel.kt         - Lifecycle-aware ViewModel
│   └── EducationActivity.kt      - Eco tips screen
└── utils/
    └── SyncWorker.kt     - WorkManager background sync
```

### Tech Stack
| Component | Technology |
|-----------|-----------|
| Language | Kotlin |
| Camera | CameraX |
| Location | FusedLocationProviderClient |
| Local DB | Room (SQLite) |
| Cloud | Firebase Firestore |
| Architecture | MVVM + LiveData |
| Background sync | WorkManager |
| UI | Material Design 3 |

### Success Criteria Met
✅ Works offline (Room DB caches, syncs when signal returns)
✅ GPS coordinates displayed on screen during report
✅ Nature-Friendly colors (Greens/Earth tones)
