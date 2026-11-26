# Validation

Checked on November 26, 2026 using the Pixel_10 Android emulator.

| Check | Result |
| --- | --- |
| `assembleDebug` | Passed |
| `testDebugUnitTest` | All 3 tests passed |
| `lintDebug` | Passed with no errors; 4 dependency update warnings |
| Online launch | Loaded all 10 contacts from JSONPlaceholder |
| Select contact | Opened Leanne Graham through the numeric ID route |
| Complete details | Verified identity, contact, address, geo and company fields against the live `/users/1` response |
| Scroll | Company name, catch phrase and business fields were visible after scrolling |
| Phone | Opened the Android dialer with `1-770-736-8031,56442` populated; no call placed |
| Offline launch | Displayed a connection error with Retry after Wi-Fi and mobile data were disabled |
| Retry | Reloaded all 10 contacts after connectivity was restored |
| Back | Returned from details to the contact list |

The remaining lint warnings suggest newer versions of the Android Gradle plugin, Compose BOM, Compose compiler plugin and test-only MockWebServer. The pinned combination was built and tested successfully. No physical device test was performed.
