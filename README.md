# Bus Go

**Find routes. Explore nearby stops. Travel with confidence.**

Bus Go is an Android app prototype for exploring bus routes and nearby stops. It includes route search and favourites, a Google Maps/Places-based nearby-stop view, Firebase sign-in, and an SOS feature for sending your location to trusted contacts.

> **Project status:** This is a prototype, not a live transit information service. Bus tracker schedules are sample data and are not real-time arrival predictions. Review [Security](SECURITY.md) and [Privacy](PRIVACY.md) before using the app with real accounts or personal information.

## Features

- **Account sign-in:** Email/password and Google sign-in through Firebase Authentication.
- **Route search:** Filter routes and stops using the route data bundled in `routes.csv`.
- **Favourites:** Save and remove favourite routes on the device.
- **Nearby stops:** Use your location and Google Places to search for nearby bus stations and open directions in Google Maps.
- **Bus tracker:** The in-app schedule is sample data; use its link to open the official BMTC timetable/AVLS portal for current information.
- **Trusted contacts and SOS:** Choose contacts and send them an SMS containing your last known location when you confirm SOS and grant the required permissions.

## Technology

- Kotlin and Android Views
- Android Gradle Plugin and Gradle Kotlin DSL
- Firebase Authentication and Google Sign-In
- Google Maps, Places, and location services
- Material Components for Android

## Requirements

- Android Studio with Android SDK 36
- JDK 17 or later for the Android Gradle Plugin
- Android device or emulator running Android 7.0 (API 24) or later
- A Firebase project configured for this application
- Google Maps and Places API access for map and nearby-stop features

## Get started

1. Clone the repository and open it in Android Studio:

   ```shell
   git clone https://github.com/Charis-E-Shiny/BusGo.git
   cd BusGo
   ```

2. In Firebase Console, create a project and register an Android app with application ID `com.example.buss`. Enable Email/Password and Google under **Authentication → Sign-in method**, and configure the Android signing certificate fingerprints needed by Google sign-in.

3. Download the Firebase Android configuration file and place it at `app/google-services.json`. This file is ignored by Git; do not commit it.

4. Enable the required Google Maps and Places APIs in Google Cloud. Add `MAPS_API_KEY=your-restricted-key` to the root `local.properties` file (alongside any `sdk.dir` entry Android Studio created). Restrict the key to this app and the APIs it needs. `local.properties` is ignored by Git; do not commit API keys or other credentials.

5. Sync Gradle, then build or test:

   ```powershell
   .\gradlew.bat test
   .\gradlew.bat assembleDebug
   ```

   Install and run the app from Android Studio on a connected device or emulator. Location, SMS, and contact-related features require the relevant Android permissions and device capabilities.

## Project layout

```text
app/
  src/main/java/com/example/buss/   Kotlin activities, models, and helpers
  src/main/res/                     Android layouts, resources, and themes
  src/main/assets/routes.csv        Bundled route data
  src/test/                         Local unit tests
  src/androidTest/                  Instrumented Android tests
gradle/                             Gradle wrapper and dependency versions
```

## Before using or releasing

- The bus tracker displays hard-coded sample schedules, not live transit data.
- Review [SECURITY.md](SECURITY.md): profile details and trusted contacts are stored locally, and Google API keys embedded in an app can be extracted. Avoid sensitive personal data and restrict any API keys.
- Review [PRIVACY.md](PRIVACY.md) and prepare an accurate, legally reviewed privacy notice before public distribution.
- Restrict and rotate any API keys that have been committed or shared. Mobile app keys can be extracted from an APK.
- Test sign-in, permissions, location, and SMS behavior on supported devices before distribution.

## Contributing

Bug reports, documentation fixes, and code contributions are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a change. Do not include passwords, API keys, personal information, or screenshots containing real user data in issues or pull requests.

## Security

Please report suspected vulnerabilities privately rather than posting sensitive details publicly. See [SECURITY.md](SECURITY.md).

## Privacy

See [PRIVACY.md](PRIVACY.md) for a summary of data handled by the current app code. It is a maintainer document, not a publishable legal privacy policy.
