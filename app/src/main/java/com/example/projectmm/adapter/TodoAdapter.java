package com.example.projectmm.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.example.projectmm.R;
import com.example.projectmm.databinding.ItemTodoBinding;
import com.example.projectmm.model.TodoItem;

import java.util.ArrayList;

/**
 * Собственный адаптер для списка задач (наследник ArrayAdapter<TodoItem>).
 * Переводит каждый объект TodoItem из коллекции ArrayList в оформленную строку item_todo.xml.
 */
public class TodoAdapter extends ArrayAdapter<TodoItem> {

    public TodoAdapter(@NonNull Context context, @NonNull ArrayList<TodoItem> tasks) {
        // Передаём 0 вместо ресурса разметки, так как создаём разметку сами в getView()
        super(context, 0, tasks);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Шаг 1: создаём новую строку (inflate) или переиспользуем вышедшую за экран (bind)
        ItemTodoBinding binding;
        if (convertView == null) {
            binding = ItemTodoBinding.inflate(
                    LayoutInflater.from(getContext()), parent, false);
            convertView = binding.getRoot();
        } else {
            binding = ItemTodoBinding.bind(convertView);
        }

        // Шаг 2: получаем объект TodoItem по его позиции в списке
        TodoItem item = getItem(position);

        // Шаг 3: заполняем элементы строки через ViewBinding и геттеры модели
        if (item != null) {
            binding.tvTitle.setText(item.getTitle());
            binding.tvCategory.setText(item.getCategory());
            binding.tvPriority.setText("Priority: " + item.getPriority());

            String summary = item.getDurationMinutes() + " min";
            if (item.getPrepMinutes() > 0) {
                summary += " · +" + item.getPrepMinutes() + " min prep";
            }
            summary += " · " + item.getTimesPerWeek() + "x/week";
            binding.tvTimeSummary.setText(summary);

            applyCategoryStyle(binding, item.getCategory());
        }

        // Шаг 4: возвращаем готовую строку для отображения в ListView
        return convertView;
    }

    private void applyCategoryStyle(ItemTodoBinding binding, String category) {
        int barColor = R.color.purple_neon;
        int pastelColor = R.color.purple_pastel;
        int textColor = R.color.purple;

        if ("Sport".equalsIgnoreCase(category)) {
            barColor = R.color.orange_neon;
            pastelColor = R.color.orange_pastel;
            textColor = R.color.orange;
        } else if ("Entertainment".equalsIgnoreCase(category)) {
            barColor = R.color.pink_neon;
            pastelColor = R.color.pink_pastel;
            textColor = R.color.pink;
        } else if ("Hobby".equalsIgnoreCase(category)) {
            barColor = R.color.blue_neon;
            pastelColor = R.color.blue_pastel;
            textColor = R.color.blue;
        } else if ("Chores".equalsIgnoreCase(category)) {
            barColor = R.color.yellow;
            pastelColor = R.color.yellow_pastel;
            textColor = R.color.orange;
        }

        binding.viewCategoryBar.setBackgroundColor(ContextCompat.getColor(getContext(), barColor));
        binding.tvCategory.setBackgroundColor(ContextCompat.getColor(getContext(), pastelColor));
        binding.tvCategory.setTextColor(ContextCompat.getColor(getContext(), textColor));
    }
}
