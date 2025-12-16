# Waste Management Frontend

This is the React Native frontend for the Waste Management application.

## Prerequisites

- Node.js (LTS version recommended)
- npm or yarn
- Expo CLI (`npm install -g expo-cli`)
- Android Studio (for Android Emulator) or Xcode (for iOS Simulator) - optional if using physical device with Expo Go app.

## Setup

1.  **Install Dependencies:**
    Navigate to the `frontend` directory and run:
    ```bash
    npm install
    ```

2.  **Configure API URL:**
    Open `src/services/api.js` and ensure the `BASE_URL` matches your backend environment.
    - Android Emulator: `http://10.0.2.2:8080/api`
    - iOS Simulator: `http://localhost:8080/api`
    - Physical Device: Replace with your computer's LAN IP (e.g., `http://192.168.1.5:8080/api`).

3.  **Run the App:**
    ```bash
    npx expo start
    ```
    - Press `a` for Android Emulator.
    - Press `i` for iOS Simulator.
    - Scan the QR code with the Expo Go app on your physical device.

## Project Structure

- **src/components**: Reusable UI components (Forms, Cards, Map).
- **src/screens**: Main application screens.
- **src/services**: API communication logic.
- **src/utils**: Helper functions (Location, Image picking).
- **src/styles**: Global styles and colors.

## Features

- **Report Waste**: Capture photo, get GPS location, and submit a report.
- **View Reports**: See a list of pending reports and their locations on a map.
