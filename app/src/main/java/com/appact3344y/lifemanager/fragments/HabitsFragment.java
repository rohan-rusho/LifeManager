package com.appact3344y.lifemanager.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.activities.DetailsActivity;
import com.appact3344y.lifemanager.adapter.HabitAdapter;
import com.appact3344y.lifemanager.model.HabitModel;
import com.appact3344y.lifemanager.repository.LifeRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Calendar;

public class HabitsFragment extends Fragment implements HabitAdapter.OnHabitClickListener {

    private RecyclerView rvHabits;
    private HabitAdapter adapter;
    private LifeRepository repository;
    private FloatingActionButton fabAddHabit;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_habits, container, false);

        rvHabits = view.findViewById(R.id.rvHabits);
        fabAddHabit = view.findViewById(R.id.fabAddHabit);

        rvHabits.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HabitAdapter();
        adapter.setOnHabitClickListener(this);
        rvHabits.setAdapter(adapter);

        repository = new LifeRepository(requireActivity().getApplication());
        repository.getAllHabits().observe(getViewLifecycleOwner(), habits -> {
            adapter.setHabits(habits);
        });

        // Ensure the click listener is properly set on the button
        fabAddHabit.setOnClickListener(v -> showHabitDialog());

        return view;
    }

    private void showHabitDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_habit, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        EditText etName = dialogView.findViewById(R.id.etHabitName);
        EditText etCategory = dialogView.findViewById(R.id.etHabitCategory);
        Button btnSave = dialogView.findViewById(R.id.btnSaveHabit);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String category = etCategory.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(getContext(), "Name is required", Toast.LENGTH_SHORT).show();
                return;
            }

            repository.insertHabit(new HabitModel(name, category, 0, 0));
            dialog.dismiss();
        });

        dialog.show();
    }

    @Override
    public void onHabitComplete(HabitModel habit) {
        long today = Calendar.getInstance().getTimeInMillis();
        habit.setStreak(habit.getStreak() + 1);
        habit.setLastCompletedDate(today);
        repository.updateHabit(habit);
        Toast.makeText(getContext(), "Habit updated!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onHabitDelete(HabitModel habit) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Habit")
                .setMessage("Are you sure?")
                .setPositiveButton("Delete", (dialog, which) -> repository.deleteHabit(habit))
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onHabitEdit(HabitModel habit) {
        Intent intent = new Intent(getContext(), DetailsActivity.class);
        intent.putExtra("type", "habit");
        intent.putExtra("id", habit.getId());
        startActivity(intent);
    }
}
