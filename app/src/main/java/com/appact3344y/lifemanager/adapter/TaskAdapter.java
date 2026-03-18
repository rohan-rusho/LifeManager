package com.appact3344y.lifemanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.model.TaskModel;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskModel> tasks = new ArrayList<>();
    private OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskDelete(TaskModel task);
        void onTaskStatusChange(TaskModel task);
        void onTaskEdit(TaskModel task);
    }

    public void setOnTaskClickListener(OnTaskClickListener listener) {
        this.listener = listener;
    }

    public void setTasks(List<TaskModel> tasks) {
        this.tasks = tasks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskModel currentTask = tasks.get(position);
        holder.tvTitle.setText(currentTask.getTitle());
        holder.tvDueTime.setText("Due: " + currentTask.getDueTime());
        holder.cbCompleted.setChecked(currentTask.isCompleted());

        holder.cbCompleted.setOnClickListener(v -> {
            currentTask.setCompleted(holder.cbCompleted.isChecked());
            if (listener != null) listener.onTaskStatusChange(currentTask);
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onTaskDelete(currentTask);
        });
        
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onTaskEdit(currentTask);
        });
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitle, tvDueTime;
        private CheckBox cbCompleted;
        private ImageButton btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDueTime = itemView.findViewById(R.id.tvDueTime);
            cbCompleted = itemView.findViewById(R.id.cbCompleted);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
