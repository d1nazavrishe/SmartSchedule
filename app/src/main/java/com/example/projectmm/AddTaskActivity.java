package com.example.projectmm;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectmm.databinding.ActivityAddTaskBinding;
import com.example.projectmm.model.TodoItem;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

/**
 * Экран добавления новой задачи (AddTaskActivity) для Agile #3 (Firebase).
 * Считывает введённые пользователем поля, проверяет, что они не пустые,
 * преобразует числа через Integer.parseInt, создаёт объект TodoItem
 * и сохраняет его в Firebase Realtime Database с помощью push().setValue(task).
 */
public class AddTaskActivity extends AppCompatActivity {

    private static final String[] CATEGORIES = {"Study", "Sport", "Entertainment", "Hobby", "Chores"};
    private static final String[] PRIORITIES = {"Low", "Medium", "High"};
    private static final String[] PREFERRED_TIMES = {"Any", "Morning", "Afternoon", "Evening"};

    private ActivityAddTaskBinding binding;
    private DatabaseReference tasksRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddTaskBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Получаем ссылку на ветку "tasks" в Firebase Realtime Database
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        tasksRef = database.getReference("tasks");

        // Заполняем выпадающие списки
        binding.spCategory.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, CATEGORIES));
        binding.spPriority.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, PRIORITIES));
        binding.spPriority.setSelection(1); // Medium по умолчанию
        binding.spPreferredTime.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, PREFERRED_TIMES));

        // Нажатие на кнопку "Save Task" вызывает метод saveTask()
        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTask();
            }
        });
    }

    /**
     * Считывает ввод пользователя, проверяет поля и сохраняет новый объект TodoItem в Firebase.
     */
    private void saveTask() {
        String title = binding.etTitle.getText().toString().trim();
        String durationText = binding.etDuration.getText().toString().trim();
        String prepText = binding.etPrep.getText().toString().trim();
        String timesText = binding.etTimesPerWeek.getText().toString().trim();

        // Проверяем пустые поля ДО вызова Integer.parseInt, чтобы избежать NumberFormatException
        if (title.isEmpty() || durationText.isEmpty() || prepText.isEmpty() || timesText.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationText);
        int prep = Integer.parseInt(prepText);
        int timesPerWeek = Integer.parseInt(timesText);

        String category = CATEGORIES[binding.spCategory.getSelectedItemPosition()];
        String priority = PRIORITIES[binding.spPriority.getSelectedItemPosition()];
        String preferredTime = PREFERRED_TIMES[binding.spPreferredTime.getSelectedItemPosition()];

        // Создаём объект модели через полный конструктор (правила валидации в сеттерах применяются автоматически)
        TodoItem task = new TodoItem(title, category, duration, prep,
                priority, preferredTime, timesPerWeek, false);

        // push() создаёт новый узел с уникальным ключом в Firebase, а setValue записывает туда объект
        tasksRef.push().setValue(task);

        // Закрываем экран добавления и возвращаемся к списку ListView
        finish();
    }
}
