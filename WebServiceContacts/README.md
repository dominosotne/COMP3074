# COMP 3074 Web Service Contacts

Alikhan Zhilkibayev · Student ID 101574906

An Android application for the **Consuming an External Web Service with Jetpack Compose** lab. The app loads real sample contacts from JSONPlaceholder using Kotlin, Retrofit, Gson, coroutines and Navigation Compose.

## Run in Android Studio

1. Open this `WebServiceContacts` folder in Android Studio.
2. Use JDK 21 as the Gradle JDK and install Android SDK Platform 37 when prompted.
3. Sync Gradle. The wrapper downloads Gradle 9.6.0 automatically.
4. Start an emulator or connect an Android device running Android 7.0 / API 24 or later.
5. Run the `app` configuration with an Internet connection.

No API key is required. Android Studio creates `local.properties` for the local SDK path; it is intentionally excluded from Git.

From PowerShell (with the Android SDK configured):

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest lintDebug
```

## Lab features

- `GET https://jsonplaceholder.typicode.com/users` populates a `LazyColumn` with a clover, name and email for each contact.
- Selecting a row passes only the numeric user ID to `details/{userId}`.
- The details destination sends a separate `GET /users/{id}` request.
- The scrolling details screen shows ID, name, username, email, phone, website, all address and geographic fields, and all company fields.
- Tapping the phone opens `ACTION_DIAL`. Extensions written as ` x123` are converted to a dialer pause followed by the extension. The user chooses whether to call.
- Both screens have loading and error states and Retry buttons. Coroutine cancellation is preserved.
- The manifest declares `INTERNET` and a dialer visibility query. No call permission is needed.
- Back returns to the contact list. Light and dark themes follow the device setting.

## Source organization

```text
app/src/main/java/com/example/webservicecontacts/
  MainActivity.kt
  ContactApp.kt
  model/User.kt
  network/JsonPlaceholderApi.kt
  network/RetrofitInstance.kt
  ui/ContactListScreen.kt
  ui/ContactDetailsScreen.kt
  ui/UiState.kt
  ui/StateContent.kt
  ui/PhoneIntents.kt
  ui/theme/Theme.kt
```

The unit tests use a local MockWebServer to check both endpoint paths, nested JSON mapping and HTTP failure propagation. Test records are used only in tests; the application always requests JSONPlaceholder. See [validation results](VALIDATION.md) and the [emulator screenshots](screenshots/).

## Demonstrate the application

1. Launch online and confirm the contact names appear after loading.
2. Select a contact and compare its details with `/users/{id}`. Scroll through Address and Company.
3. Tap the phone and confirm the dialer contains the number; return without calling.
4. Use Back to return to the list.
5. Disable Wi-Fi and mobile data in the emulator, restart the app and confirm an error appears. Restore connectivity and select Retry.

## Upload to GitHub

Create an empty GitHub repository, then run these commands inside this folder. Replace the example URL with your repository URL:

```powershell
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
git push -u origin main
```

This folder is initialized as a local Git repository. If you extracted the ZIP instead, initialize it first:

```powershell
git init -b main
git add .
git commit -m "Complete COMP3074 web service contacts lab"
```

Submit your GitHub repository link for the lab. Do not upload `local.properties`, build output, `.gradle` or `.idea`.

## References

- [Lab data source](https://jsonplaceholder.typicode.com/users)
- [Navigation Compose](https://developer.android.com/develop/ui/compose/navigation)
- [Android common intents](https://developer.android.com/guide/components/intents-common)
- [Retrofit](https://square.github.io/retrofit/)
