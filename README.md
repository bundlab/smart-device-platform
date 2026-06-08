
# Smart Device System

A full-stack smart device management system with a **Ktor** (Kotlin) backend and **Flutter** (Linux desktop) frontend.

## 🔧 Backend Setup & Execution (Ktor)

The backend uses the Gradle build system. Configuration files are located at the root of the `backend/` folder.

1. Navigate to the backend directory:

    ```bash
    cd backend

2. Clean old artifacts and start the development server:

    ```Bash
    ./gradlew clean run

The server runs locally by default at http://127.0.0.1:8086.

API Endpoints

GET /devices — Fetches the complete list of registered smart devices and their current metrics.

## 💻 Frontend Setup & Execution (Flutter)
The frontend targets the Linux desktop environment for administrative control panels.

1. Navigate to the project root (where ```pubspec.yaml``` lives):

    ```Bash
    cd ..

2. Clear the build cache (recommended if the project directory has moved or you encounter build issues):

    ```Bash
    flutter clean

3. Launch the application in debug mode on Linux:

    ```Bash
    flutter run -d linux

## 🛠️ Project Structure
```plaintext
smart-device-system/
├── backend/                  # Kotlin / Ktor Backend Service
│   ├── build.gradle.kts      # Project build configurations
│   ├── settings.gradle.kts   # Project settings
│   ├── gradlew               # Gradle wrapper executable
│   └── src/main/kotlin/      # Kotlin source files (Application.kt, etc.)
└── lib/                      # Flutter Frontend Application
    ├── main.dart             # App Entry Point
    ├── screens/              # UI Screen Layouts (dashboard_screen.dart, etc.)
    └── services/             # API Network Clients (api_service.dart)
```

## 💡 Troubleshooting
1. ```ClassNotFoundException: ApplicationKt```

If the backend throws a class notation error, verify that ```build.gradle.kts``` and ```settings.gradle.kts``` are in the root of the ```/backend``` directory (not nested inside ```src/```. Run ```./gradlew clean run``` to force re-indexing.

2. ```SocketException: Connection refused (errno = 111)``` 

If the Flutter app displays network handshake errors, ensure the Ktor backend is running before launching the Flutter app. Verify the server is listening on port 8086:

    
    sudo lsof -i :8086

3. CMake Cache Mismatch

If you get a CMakeCache error when executing flutter run, run flutter clean to clear paths from previous build environments.

## 📄 License
This project is open-source and available under the MIT License.
