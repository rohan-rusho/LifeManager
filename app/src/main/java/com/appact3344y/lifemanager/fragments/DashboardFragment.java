package com.appact3344y.lifemanager.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.adapter.RecentActivityAdapter;
import com.appact3344y.lifemanager.model.ActivityModel;
import com.appact3344y.lifemanager.model.HabitModel;
import com.appact3344y.lifemanager.model.NoteModel;
import com.appact3344y.lifemanager.model.TaskModel;
import com.appact3344y.lifemanager.repository.LifeRepository;

import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private TextView tvTasksToday, tvNotesToday, tvProductivityScore;
    private RecyclerView rvRecentActivity;
    private RecentActivityAdapter activityAdapter;
    private LifeRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        tvTasksToday = view.findViewById(R.id.tvTasksToday);
        tvNotesToday = view.findViewById(R.id.tvNotesToday);
        tvProductivityScore = view.findViewById(R.id.tvProductivityScore);
        rvRecentActivity = view.findViewById(R.id.rvRecentActivity);

        rvRecentActivity.setLayoutManager(new LinearLayoutManager(getContext()));
        activityAdapter = new RecentActivityAdapter(getContext());
        rvRecentActivity.setAdapter(activityAdapter);

        repository = new LifeRepository(requireActivity().getApplication());

        observeData();

        return view;
    }

    private void observeData() {
        repository.getAllTasks().observe(getViewLifecycleOwner(), tasks -> {
            updateDashboardStats();
            updateRecentActivities();
        });

        repository.getAllHabits().observe(getViewLifecycleOwner(), habits -> {
            updateRecentActivities();
        });

        repository.getAllNotes().observe(getViewLifecycleOwner(), notes -> {
            updateDashboardStats();
            updateRecentActivities();
        });
    }

    private void updateDashboardStats() {
        List<TaskModel> tasks = repository.getAllTasks().getValue();
        List<NoteModel> notes = repository.getAllNotes().getValue();

        if (tasks != null) {
            tvTasksToday.setText(String.valueOf(tasks.size()));
            int completed = 0;
            for (TaskModel task : tasks) {
                if (task.isCompleted()) completed++;
            }
            int score = tasks.isEmpty() ? 0 : (completed * 100 / tasks.size());
            tvProductivityScore.setText(score + "%");
        }

        if (notes != null) {
            tvNotesToday.setText(String.valueOf(notes.size()));
        }
    }

    private void updateRecentActivities() {
        List<ActivityModel> activities = new ArrayList<>();
        
        List<TaskModel> tasks = repository.getAllTasks().getValue();
        if (tasks != null) {
            for (int i = 0; i < Math.min(tasks.size(), 3); i++) {
                TaskModel t = tasks.get(i);
                activities.add(new ActivityModel(t.getTitle(), "Task due: " + t.getDueTime(), "Today", android.R.drawable.ic_menu_agenda, "task", t.getId()));
            }
        }

        List<HabitModel> habits = repository.getAllHabits().getValue();
        if (habits != null) {
            for (int i = 0; i < Math.min(habits.size(), 2); i++) {
                HabitModel h = habits.get(i);
                activities.add(new ActivityModel(h.getName(), "Streak: " + h.getStreak(), "Active", android.R.drawable.ic_menu_directions, "habit", h.getId()));
            }
        }

        List<NoteModel> notes = repository.getAllNotes().getValue();
        if (notes != null) {
            for (int i = 0; i < Math.min(notes.size(), 2); i++) {
                NoteModel n = notes.get(i);
                activities.add(new ActivityModel(n.getTitle(), n.getDescription(), n.getDateCreated(), android.R.drawable.ic_menu_edit, "note", n.getId()));
            }
        }

        activityAdapter.setActivities(activities);
    }
}
