# Privacy and data handling

> **Draft for maintainers; not a publishable legal privacy policy.** Confirm the Firebase and Google Cloud configuration, service providers, retention practices, contact details, and applicable legal requirements before publishing or distributing the app.

## Data handled by the current code

Based on the application code and dependencies in this repository:

- Firebase Authentication handles email/password and Google sign-in credentials and account identity.
- The app stores profile details such as name, email, mobile number, and gender in Android SharedPreferences. Some account-related values are handled locally by the app.
- Favourite routes, user display details, and trusted contact names and phone numbers are stored locally on the device using SharedPreferences.
- When a user selects **Nearby Stops**, the app can access the device's last known location and sends location/search requests to Google Maps and Places services to display nearby results.
- When a user confirms SOS and grants location and SMS permissions, the app sends an SMS to each saved trusted contact. The message includes a Google Maps link for the last known location, or a notice that location is unavailable.
- Google Places searches can include the text entered by the user and a location bias.
- Firebase and Google Play Services may process data according to the Firebase/Google Cloud project configuration and their own terms. Verify the services and data collection enabled in the configured projects before release.

## Important limitations

This repository does not define a retention schedule, a complete account-data export or deletion workflow, a privacy contact, or a user-facing privacy notice. Removing an account from the app does not by itself establish that all related data held by service providers is deleted.

The current app stores account-related information, including passwords, in local preferences without a suitable secure-storage design. Do not use real account passwords or sensitive personal data with this prototype until this is addressed. Review [SECURITY.md](SECURITY.md) before testing or distributing it.

## Release checklist

Before publishing a user-facing privacy notice, maintainers must:

- Identify the responsible organization and provide a valid privacy contact.
- Confirm what Firebase and Google services are enabled and what data they process.
- Document purposes, lawful basis where applicable, retention/deletion periods, user rights, and how account/data deletion is handled.
- Verify Analytics configuration and disclose any collected diagnostics or usage data.
- Minimize locally stored personal information and protect it appropriately.
- Obtain legal review for each target jurisdiction and keep the published notice aligned with the released app.
