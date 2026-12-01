package com.example.projectmm;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projectmm.databinding.ActivityScheduleBinding;

/**
 * Экран почасового расписания (ScheduleActivity).
 * На текущем этапе проекта представляет визуальный макет расписания по дням недели (Sun - Sat)
 * и общей загруженности дня. Логика базы данных будет подключена на следующих этапах курса.
 */
public class ScheduleActivity extends AppCompatActivity {

    private ActivityScheduleBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityScheduleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        setupDayButtons();

        binding.btnOpenTodo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ScheduleActivity.this, TodoListActivity.class));
                finish();
            }
        });
    }

    private void setupDayButtons() {
        bindDayButton(binding.btnSun, "Sunday");
        bindDayButton(binding.btnMon, "Monday");
        bindDayButton(binding.btnTue, "Tuesday");
        bindDayButton(binding.btnWed, "Wednesday");
        bindDayButton(binding.btnThu, "Thursday");
        bindDayButton(binding.btnFri, "Friday");
        bindDayButton(binding.btnSat, "Saturday");
    }

    private void bindDayButton(Button button, final String dayName) {
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.tvSelectedDay.setText(dayName + " Schedule");
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_todo) {
            startActivity(new Intent(this, TodoListActivity.class));
            finish();
            return true;
        } else if (id == R.id.action_schedule) {
            Toast.makeText(this, "You are already on Weekly Schedule", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_ai) {
            startActivity(new Intent(this, AiAssistantActivity.class));
            finish();
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About SmartSchedule")
                    .setMessage("Weekly Schedule screen preview. Database integration coming soon!")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (id == R.id.action_exit) {
            showExitDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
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
