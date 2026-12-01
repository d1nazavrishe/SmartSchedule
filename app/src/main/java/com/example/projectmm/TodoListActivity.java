package com.example.projectmm;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projectmm.adapter.TodoAdapter;
import com.example.projectmm.databinding.ActivityTodoListBinding;
import com.example.projectmm.databinding.DialogAddTodoBinding;
import com.example.projectmm.model.TodoItem;

import java.util.ArrayList;

/**
 * Экран списка дел (To-Do List).
 * Хранит задачи в динамической коллекции ArrayList<TodoItem>,
 * отображает их в ListView с помощью собственного адаптера TodoAdapter,
 * а при нажатии на строку открывает TaskDetailsActivity.
 */
public class TodoListActivity extends AppCompatActivity {

    // Общая коллекция задач в памяти на время работы приложения
    private static ArrayList<TodoItem> tasks;

    private ActivityTodoListBinding binding;
    private TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityTodoListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        // Инициализируем стартовый список из 6 задач (если он ещё не создан)
        initSampleTasksIfNeeded();

        // Подключаем собственный адаптер TodoAdapter к ListView
        adapter = new TodoAdapter(this, tasks);
        binding.lvTasks.setAdapter(adapter);

        // Нажатие на строку списка передаёт выбранный TodoItem (Serializable) в TaskDetailsActivity
        binding.lvTasks.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TodoItem selected = tasks.get(position);
                Intent intent = new Intent(TodoListActivity.this, TaskDetailsActivity.class);
                intent.putExtra(TaskDetailsActivity.EXTRA_TODO_ITEM, selected);
                startActivity(intent);
            }
        });

        // Кнопка "+" открывает диалог добавления новой задачи в ArrayList
        binding.fabAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddTaskDialog();
            }
        });
    }

    /**
     * Заполняет ArrayList стартовыми объектами модели TodoItem (минимум 5 объектов).
     */
    private void initSampleTasksIfNeeded() {
        if (tasks != null) {
            return;
        }
        tasks = new ArrayList<>();
        tasks.add(new TodoItem("Math Homework", "Study", 60, 10, "High", "Evening", 3, false));
        tasks.add(new TodoItem("Football Practice", "Sport", 90, 25, "High", "Afternoon", 2, false));
        tasks.add(new TodoItem("English Essay", "Study", 45, 5, "Medium", "Morning", 1, false));
        tasks.add(new TodoItem("Guitar Practice", "Hobby", 30, 0, "Medium", "Evening", 3, false));
        tasks.add(new TodoItem("Watch Movie with Friends", "Entertainment", 120, 15, "Low", "Evening", 1, false));
        tasks.add(new TodoItem("Clean Desk & Room", "Chores", 30, 0, "Low", "Afternoon", 1, true));
    }

    /**
     * Диалог добавления новой задачи в список (на базе androidx.appcompat.app.AlertDialog).
     */
    private void showAddTaskDialog() {
        final DialogAddTodoBinding dialogBinding = DialogAddTodoBinding.inflate(getLayoutInflater());

        final String[] categories = {"Study", "Sport", "Entertainment", "Hobby", "Chores"};
        final String[] priorities = {"Low", "Medium", "High"};
        final String[] times = {"Any", "Morning", "Afternoon", "Evening"};

        dialogBinding.spCategory.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, categories));
        dialogBinding.spPriority.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, priorities));
        dialogBinding.spPriority.setSelection(1);
        dialogBinding.spPreferredTime.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, times));

        new AlertDialog.Builder(this)
                .setTitle("Add New Task")
                .setView(dialogBinding.getRoot())
                .setPositiveButton("Add", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String title = dialogBinding.etTitle.getText().toString().trim();
                        if (title.isEmpty()) {
                            Toast.makeText(TodoListActivity.this,
                                    "Please enter a task title", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        int duration = parseNumber(dialogBinding.etDuration.getText().toString(), 60);
                        int prep = parseNumber(dialogBinding.etPrep.getText().toString(), 0);
                        int timesWeek = parseNumber(dialogBinding.etTimesPerWeek.getText().toString(), 1);
                        String category = categories[dialogBinding.spCategory.getSelectedItemPosition()];
                        String priority = priorities[dialogBinding.spPriority.getSelectedItemPosition()];
                        String prefTime = times[dialogBinding.spPreferredTime.getSelectedItemPosition()];

                        TodoItem newItem = new TodoItem(
                                title, category, duration, prep, priority, prefTime, timesWeek, false
                        );
                        tasks.add(newItem);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(TodoListActivity.this, "Task added!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private int parseNumber(String raw, int fallback) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (Exception e) {
            return fallback;
        }
    }

    // --- Верхнее меню с тремя точками (OptionsMenu) ---

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_todo) {
            Toast.makeText(this, "You are already on To-Do List", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_schedule) {
            startActivity(new Intent(this, ScheduleActivity.class));
            finish();
            return true;
        } else if (id == R.id.action_ai) {
            startActivity(new Intent(this, AiAssistantActivity.class));
            finish();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        } else if (id == R.id.action_exit) {
            showExitDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About SmartSchedule")
                .setMessage("SmartSchedule helps students organize their To-Do tasks, daily workload and weekly schedule.")
                .setPositiveButton("OK", null)
                .show();
    }

    /**
     * Диалог подтверждения выхода из приложения (по заданию урока Menus & Dialogs).
     */
    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Exit App")
                .setMessage("Are you sure you want to close SmartSchedule?")
                .setPositiveButton("Yes, exit", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}
