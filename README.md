# SmartSchedule (ProjectMM)

**Student:** [Your Full Name]

## Screens Overview

- **SplashActivity (`activity_splash.xml`)** — animated splash screen (`scale` + `alpha`) that runs a background `Thread` for 3 seconds and transitions automatically to `LoginActivity`.
- **LoginActivity (`activity_login.xml`)** — sign-in screen with email/password validation, `Intent` data reception from registration, and "Remember me" persistence using `SharedPreferences`, `MaterialCheckBox`, and `Snackbar`.
- **RegisterActivity (`activity_register.xml`)** — sign-up screen validating email format, minimum 6-character password, and password confirmation (`setError`), passing credentials via `Intent extras`.
- **TodoListActivity (`activity_todo_list.xml`)** — reads `TodoItem` objects in real time from **Firebase Realtime Database** (`ValueEventListener`) into an `ArrayList<TodoItem>` displayed inside a `ListView` via custom `TodoAdapter` (`ViewBinding`). Short click opens `TaskDetailsActivity` (`Serializable`), long click deletes the item from Firebase (`removeValue()`), and `+ Add New Task` opens `AddTaskActivity`.
- **AddTaskActivity (`activity_add_task.xml`)** — dedicated form screen that validates user input, creates a `TodoItem`, and saves it to Firebase Realtime Database using `push().setValue(...)`.
- **TaskDetailsActivity (`activity_task_details.xml`)** — displays all attributes of a selected `TodoItem` object (`title`, `category`, `durationMinutes`, `prepMinutes`, `priority`, `preferredTime`, `timesPerWeek`, `completed`).
- **ScheduleActivity (`activity_schedule.xml`)** — weekly schedule UI layout (`Sun–Sat` day selector, daily workload indicator, and hourly timeline preview).
- **AiAssistantActivity (`activity_ai_assistant.xml`)** — AI planner chat UI layout prepared for upcoming stages of the project.
