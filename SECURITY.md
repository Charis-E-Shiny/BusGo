# Security Policy

## Project status

Bus Go is a prototype and is not ready for production use with real accounts or sensitive personal data. Account-related information, including passwords, is stored in local preferences without an appropriate secure-storage design. The app also contains client-side configuration for Google services; values shipped in an Android app can be extracted.

## Reporting a vulnerability

Please do not publish vulnerability details in a public issue or pull request. Use GitHub's private vulnerability reporting for this repository if it is enabled. Otherwise, contact the repository maintainer privately through GitHub and include:

- A concise description of the affected component and impact
- Reproduction steps or a proof of concept that does not access another person's data
- Any suggested mitigation

Do not include real credentials, personal information, contact details, or location data. Allow the maintainer a reasonable opportunity to investigate and coordinate a fix before public disclosure.

## Security notes

- Do not use real passwords or sensitive personal data with the current prototype.
- Do not commit `google-services.json`, API keys, signing keys, or other credentials.
- Restrict Google API keys to the required APIs and Android application. Rotate any key that has been committed or exposed.
- Treat all values shipped in an APK as public; keep private credentials and privileged operations on a trusted backend.
- Review authentication, local data storage, permissions, and data deletion behavior before release.
