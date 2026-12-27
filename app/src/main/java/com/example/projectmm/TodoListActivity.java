package com.example.projectmm;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projectmm.adapter.TodoAdapter;
import com.example.projectmm.databinding.ActivityTodoListBinding;
import com.example.projectmm.model.TodoItem;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

/**
 * Экран списка дел (To-Do List), подключённый к Firebase Realtime Database.
 * - Читает объекты TodoItem из ветки "tasks" в реальном времени через ValueEventListener;
 * - Отображает их в ListView через собственный адаптер TodoAdapter;
 * - Обычное нажатие открывает экран деталей TaskDetailsActivity (Serializable);
 * - Долгое нажатие удаляет объект из Firebase по его ключу (removeValue);
 * - Кнопка "+ Add New Task" открывает экран добавления AddTaskActivity.
 */
public class TodoListActivity extends AppCompatActivity {

    private ActivityTodoListBinding binding;
    private ArrayList<TodoItem> tasks;
    private TodoAdapter adapter;
    private DatabaseReference tasksRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityTodoListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        // Создаём пустую коллекцию и подключаем адаптер к ListView
        tasks = new ArrayList<>();
        adapter = new TodoAdapter(this, tasks);
        binding.lvTasks.setAdapter(adapter);

        // Подключаемся к ветке "tasks" в Firebase Realtime Database
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        tasksRef = database.getReference("tasks");

        // Слушатель чтения из Firebase (срабатывает при загрузке и при любом изменении данных)
        tasksRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                tasks.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    TodoItem task = child.getValue(TodoItem.class);
                    if (task != null) {
                        task.setKey(child.getKey());
                        tasks.add(task);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(TodoListActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // Кнопка перехода на экран добавления новой задачи (AddTaskActivity)
        binding.btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TodoListActivity.this, AddTaskActivity.class);
                startActivity(intent);
            }
        });

        // Короткое нажатие на строку открывает подробный экран TaskDetailsActivity
        binding.lvTasks.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TodoItem selected = tasks.get(position);
                Intent intent = new Intent(TodoListActivity.this, TaskDetailsActivity.class);
                intent.putExtra(TaskDetailsActivity.EXTRA_TODO_ITEM, selected);
                startActivity(intent);
            }
        });

        // Долгое нажатие на строку удаляет выбранную задачу из Firebase по её ключу
        binding.lvTasks.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                TodoItem task = tasks.get(position);
                if (task.getKey() != null) {
                    tasksRef.child(task.getKey()).removeValue();
                    Toast.makeText(TodoListActivity.this,
                            "Deleted: " + task.getTitle(), Toast.LENGTH_SHORT).show();
                }
                return true;
            }
        });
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
                .setMessage("SmartSchedule stores and syncs your To-Do tasks in real time using Firebase Realtime Database.")
                .setPositiveButton("OK", null)
                .show();
    }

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
