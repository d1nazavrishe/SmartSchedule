package com.example.projectmm;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projectmm.databinding.ActivityAiAssistantBinding;

/**
 * Экран ИИ-помощника (AiAssistantActivity).
 * На текущем этапе содержит готовый дизайн экрана чата и верхнее меню навигации.
 * Подключение реального ИИ будет добавлено на следующих этапах проекта.
 */
public class AiAssistantActivity extends AppCompatActivity {

    private ActivityAiAssistantBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAiAssistantBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        binding.btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = binding.etPrompt.getText().toString().trim();
                if (text.isEmpty()) {
                    Toast.makeText(AiAssistantActivity.this,
                            "Please enter a message first", Toast.LENGTH_SHORT).show();
                    return;
                }
                binding.etPrompt.setText("");
                Toast.makeText(AiAssistantActivity.this,
                        "AI Assistant logic will be connected in the next stage!",
                        Toast.LENGTH_SHORT).show();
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
            startActivity(new Intent(this, ScheduleActivity.class));
            finish();
            return true;
        } else if (id == R.id.action_ai) {
            Toast.makeText(this, "You are already on AI Assistant", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About SmartSchedule")
                    .setMessage("AI Assistant screen preview. Smart scheduling AI will be added in future lessons!")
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
