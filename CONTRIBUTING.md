# Contributing

Thanks for helping improve Bus Go. Keep the prototype's limitations clear: bus-tracker schedules are sample data, and the app is not a live transit service.

## Before you start

- Search existing issues and pull requests before starting substantial work.
- For a large change, open an issue first to agree on scope.
- Keep changes focused and include tests for behavior changes.
- Never include passwords, API keys, Firebase configuration files, personal information, or real location/contact data in a change.

## Development setup

1. Install Android Studio, JDK 17 or later, and Android SDK 36.
2. Set up Firebase Authentication and the local `app/google-services.json` file as described in the README.
3. Add a restricted `MAPS_API_KEY` to the root `local.properties` file and enable Maps and Places API access. Keep API keys out of commits.
4. Open the project in Android Studio and sync Gradle.

## Validate changes

Run the unit tests and build the app before submitting:

```powershell
.\gradlew.bat test
.\gradlew.bat assembleDebug
```

For Android UI or permission changes, also test on a device or emulator where practical. Do not use real personal data in screenshots.

## Pull requests

- Explain the problem and the approach.
- List the checks you ran and any checks you could not run.
- Call out changes to authentication, permissions, location, SMS, privacy, or external services.
- Update relevant documentation when behavior or setup changes.
- Do not commit `google-services.json`, API keys, signing keys, generated build output, or user data.
