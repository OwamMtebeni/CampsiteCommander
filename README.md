# CampsiteCommander

Android app for managing camping gear. Built in Kotlin for mobile development practicum.

## 1. How to Run
1. Clone the repo: `git clone [https://github.com/OwamMtebeni/CampsiteCommander]`
2. Open in Android Studio > Let Gradle sync
3. Run on emulator or physical device API 21+
4. Use Android Studio Logcat to view logging output

## 2. Features
- Add gear items: name, category, quantity, comments
- Display gear in a scrollable list using RecyclerView
- Show total item count
- Splash screen on app launch
- Input validation and logging for debugging

## 3. Logging Used
Logging is implemented in `MainActivity.kt` using `Log.d()` and `Log.e()` to track:
- Button clicks: "Add Gear button clicked"<img width="1920" height="1080" alt="Campsite (5)" src="https://github.com/user-attachments/assets/c05e48fc-fea7-4cd3-855c-ca03952e7633" />

- Validation errors: "Empty field error"
- Data added: "Gear item added:"<img width="1920" height="1080" alt="Campsite (2)" src="https://github.com/user-attachments/assets/271e5be0-56b3-4417-959f-6c6eb526721f" />


Check Logcat with filter `CampsiteCommander` to see output.
