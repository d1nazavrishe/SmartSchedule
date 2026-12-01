package com.example.projectmm.model;

import java.io.Serializable;

/**
 * Класс модели задачи из списка дел (To-Do).
 * Находится в пакете model, реализует Serializable для передачи через Intent между экранами.
 * Все поля инкапсулированы (private), а проверки корректности выполняются внутри сеттеров.
 */
public class TodoItem implements Serializable {

    private String title;           // Название задачи (например, "Math Homework")
    private String category;        // Категория: Study, Sport, Entertainment, Hobby, Chores
    private int durationMinutes;    // Длительность выполнения в минутах (1 - 720)
    private int prepMinutes;        // Время на подготовку / дорогу в минутах (0 - 180)
    private String priority;        // Приоритет: Low, Medium, High
    private String preferredTime;   // Желаемое время суток: Morning, Afternoon, Evening, Any
    private int timesPerWeek;       // Сколько раз в неделю нужно выполнить (1 - 7)
    private boolean completed;      // Выполнена ли задача (true / false)

    /**
     * Полный конструктор: задаёт все свойства через сеттеры,
     * чтобы проверки валидности срабатывали и при создании объекта.
     */
    public TodoItem(String title, String category, int durationMinutes, int prepMinutes,
                    String priority, String preferredTime, int timesPerWeek, boolean completed) {
        setTitle(title);
        setCategory(category);
        setDurationMinutes(durationMinutes);
        setPrepMinutes(prepMinutes);
        setPriority(priority);
        setPreferredTime(preferredTime);
        setTimesPerWeek(timesPerWeek);
        setCompleted(completed);
    }

    // --- Геттеры и сеттеры с проверкой корректности (Validation) ---

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = "Untitled Task";
        } else {
            this.title = title.trim();
        }
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if ("Study".equalsIgnoreCase(category)
                || "Sport".equalsIgnoreCase(category)
                || "Entertainment".equalsIgnoreCase(category)
                || "Hobby".equalsIgnoreCase(category)
                || "Chores".equalsIgnoreCase(category)) {
            // Приводим первую букву к заглавной
            String clean = category.trim();
            this.category = clean.substring(0, 1).toUpperCase() + clean.substring(1).toLowerCase();
        } else {
            this.category = "Study";
        }
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes >= 1 && durationMinutes <= 720) {
            this.durationMinutes = durationMinutes;
        } else {
            this.durationMinutes = 30;
        }
    }

    public int getPrepMinutes() {
        return prepMinutes;
    }

    public void setPrepMinutes(int prepMinutes) {
        if (prepMinutes >= 0 && prepMinutes <= 180) {
            this.prepMinutes = prepMinutes;
        } else {
            this.prepMinutes = 0;
        }
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        if ("Low".equalsIgnoreCase(priority)
                || "Medium".equalsIgnoreCase(priority)
                || "High".equalsIgnoreCase(priority)) {
            String clean = priority.trim();
            this.priority = clean.substring(0, 1).toUpperCase() + clean.substring(1).toLowerCase();
        } else {
            this.priority = "Medium";
        }
    }

    public String getPreferredTime() {
        return preferredTime;
    }

    public void setPreferredTime(String preferredTime) {
        if ("Morning".equalsIgnoreCase(preferredTime)
                || "Afternoon".equalsIgnoreCase(preferredTime)
                || "Evening".equalsIgnoreCase(preferredTime)
                || "Any".equalsIgnoreCase(preferredTime)) {
            String clean = preferredTime.trim();
            this.preferredTime = clean.substring(0, 1).toUpperCase() + clean.substring(1).toLowerCase();
        } else {
            this.preferredTime = "Any";
        }
    }

    public int getTimesPerWeek() {
        return timesPerWeek;
    }

    public void setTimesPerWeek(int timesPerWeek) {
        if (timesPerWeek >= 1 && timesPerWeek <= 7) {
            this.timesPerWeek = timesPerWeek;
        } else {
            this.timesPerWeek = 1;
        }
    }

    // По конвенции Java геттер для boolean начинается с "is", а не "get"
    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return title + " (" + category + ", " + durationMinutes + " min, " + timesPerWeek + "x/week)";
    }
}
