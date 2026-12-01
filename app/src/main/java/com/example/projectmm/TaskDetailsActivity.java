package com.example.projectmm;

import android.os.Build;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.projectmm.databinding.ActivityTaskDetailsBinding;
import com.example.projectmm.model.TodoItem;

/**
 * Экран подробной информации об одной задаче (TodoItem).
 * Получает объект TodoItem через Intent (Serializable) при нажатии на строку списка
 * и отображает все его свойства с помощью ViewBinding.
 */
public class TaskDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_TODO_ITEM = "todo_item";

    private ActivityTaskDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Подключаем ViewBinding вместо findViewById
        binding = ActivityTaskDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Получаем объект TodoItem из Intent (с учётом новой версии метода на Android 13 / API 33+)
        TodoItem item;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            item = getIntent().getSerializableExtra(EXTRA_TODO_ITEM, TodoItem.class);
        } else {
            item = (TodoItem) getIntent().getSerializableExtra(EXTRA_TODO_ITEM);
        }

        // Если экран открыли напрямую без Intent — создаём демонстрационный объект, чтобы не было null
        if (item == null) {
            item = new TodoItem("Math Homework", "Study", 60, 15,
                    "High", "Evening", 2, false);
        }

        displayTask(item);

        // Кнопка возврата закрывает текущий экран и возвращает к списку
        binding.btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    /**
     * Заполняет все текстовые поля экрана данными из объекта TodoItem.
     */
    private void displayTask(TodoItem item) {
        binding.tvTitle.setText(item.getTitle());
        binding.tvCategory.setText(item.getCategory());
        binding.tvDuration.setText("Duration: " + item.getDurationMinutes() + " min");
        binding.tvPrepTime.setText("Prep / Travel time: " + item.getPrepMinutes() + " min");
        binding.tvPriority.setText("Priority: " + item.getPriority());
        binding.tvPreferredTime.setText("Preferred time: " + item.getPreferredTime());
        binding.tvTimesPerWeek.setText("Frequency: " + item.getTimesPerWeek() + " time(s) per week");

        if (item.isCompleted()) {
            binding.tvStatus.setText("Status: Completed");
            binding.tvStatus.setBackgroundColor(ContextCompat.getColor(this, R.color.green_pastel));
            binding.tvStatus.setTextColor(ContextCompat.getColor(this, R.color.green));
        } else {
            binding.tvStatus.setText("Status: Pending");
            binding.tvStatus.setBackgroundColor(ContextCompat.getColor(this, R.color.yellow_pastel));
            binding.tvStatus.setTextColor(ContextCompat.getColor(this, R.color.orange));
        }

        // Подбираем цвет бейджа под категорию задачи
        applyCategoryColors(item.getCategory());
    }

    private void applyCategoryColors(String category) {
        int bgRes = R.color.purple_pastel;
        int textRes = R.color.purple;

        if ("Sport".equalsIgnoreCase(category)) {
            bgRes = R.color.orange_pastel;
            textRes = R.color.orange;
        } else if ("Entertainment".equalsIgnoreCase(category)) {
            bgRes = R.color.pink_pastel;
            textRes = R.color.pink;
        } else if ("Hobby".equalsIgnoreCase(category)) {
            bgRes = R.color.blue_pastel;
            textRes = R.color.blue;
        } else if ("Chores".equalsIgnoreCase(category)) {
            bgRes = R.color.yellow_pastel;
            textRes = R.color.orange;
        }

        binding.tvCategory.setBackgroundColor(ContextCompat.getColor(this, bgRes));
        binding.tvCategory.setTextColor(ContextCompat.getColor(this, textRes));
    }
}
