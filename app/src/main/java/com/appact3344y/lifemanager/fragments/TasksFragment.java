package com.appact3344y.lifemanager.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.activities.DetailsActivity;
import com.appact3344y.lifemanager.adapter.TaskAdapter;
import com.appact3344y.lifemanager.model.TaskModel;
import com.appact3344y.lifemanager.repository.LifeRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class TasksFragment extends Fragment implements TaskAdapter.OnTaskClickListener {

    private RecyclerView rvTasks;
    private TaskAdapter adapter;
    private LifeRepository repository;
    private FloatingActionButton fabAddTask;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tasks, container, false);

        rvTasks = view.findViewById(R.id.rvTasks);
        fabAddTask = view.findViewById(R.id.fabAddTask);

        rvTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TaskAdapter();
        adapter.setOnTaskClickListener(this);
        rvTasks.setAdapter(adapter);

        repository = new LifeRepository(requireActivity().getApplication());
        repository.getAllTasks().observe(getViewLifecycleOwner(), tasks -> {
            adapter.setTasks(tasks);
        });

        // Use the view passed to onCreateView to set the listener
        fabAddTask.setOnClickListener(v -> showTaskDialog());

        return view;
    }

    private void showTaskDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_task, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        EditText etTitle = dialogView.findViewById(R.id.etTaskTitle);
        EditText etDesc = dialogView.findViewById(R.id.etTaskDesc);
        EditText etTime = dialogView.findViewById(R.id.etTaskTime);
        Button btnSave = dialogView.findViewById(R.id.btnSaveTask);

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String time = etTime.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(getContext(), "Title is required", Toast.LENGTH_SHORT).show();
                return;
            }

            repository.insertTask(new TaskModel(title, desc, time, false));
            dialog.dismiss();
        });

        dialog.show();
    }

    @Override
    public void onTaskDelete(TaskModel task) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Task")
                .setMessage("Are you sure?")
                .setPositiveButton("Delete", (dialog, which) -> repository.deleteTask(task))
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onTaskStatusChange(TaskModel task) {
        repository.updateTask(task);
    }

    @Override
    public void onTaskEdit(TaskModel task) {
        Intent intent = new Intent(getContext(), DetailsActivity.class);
        intent.putExtra("type", "task");
        intent.putExtra("id", task.getId());
        startActivity(intent);
    }
}
