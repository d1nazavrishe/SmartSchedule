# SmartSchedule (ProjectMM)

**Student:** [Your Full Name]

## Screens Overview

- **SplashActivity (`activity_splash.xml`)** — animated splash screen (`scale` + `alpha`) that runs a background `Thread` for 3 seconds and transitions automatically to `LoginActivity`.
- **LoginActivity (`activity_login.xml`)** — sign-in screen with email/password validation, `Intent` data reception from registration, and "Remember me" persistence using `SharedPreferences`, `MaterialCheckBox`, and `Snackbar`.
- **RegisterActivity (`activity_register.xml`)** — sign-up screen validating email format, minimum 6-character password, and password confirmation (`setError`), passing credentials via `Intent extras`.
- **TodoListActivity (`activity_todo_list.xml`)** — displays an `ArrayList<TodoItem>` inside a `ListView` using a custom `TodoAdapter` (`ArrayAdapter<TodoItem>` + `ViewBinding`). Includes a `+` dialog for adding tasks, item click navigation (`Serializable`) to `TaskDetailsActivity`, and a `MaterialToolbar` `OptionsMenu` with an `AlertDialog` exit confirmation (`showExitDialog`).
- **TaskDetailsActivity (`activity_task_details.xml`)** — displays all attributes of a selected `TodoItem` object (`title`, `category`, `durationMinutes`, `prepMinutes`, `priority`, `preferredTime`, `timesPerWeek`, `completed`).
- **ScheduleActivity (`activity_schedule.xml`)** — weekly schedule UI layout (`Sun–Sat` day selector, daily workload indicator, and hourly timeline preview).
- **AiAssistantActivity (`activity_ai_assistant.xml`)** — AI planner chat UI layout prepared for the next stages of the project.

## Screenshots

- Splash Screen:
  ![Splash Screen](screenshots/splash.png)
- Login Screen:
  ![Login Screen](screenshots/login.png)
- Register Screen:
  ![Register Screen](screenshots/register.png)
- To-Do List Screen:
  ![To-Do List Screen](screenshots/todo_list.png)
- Task Details Screen:
  ![Task Details Screen](screenshots/task_details.png)
