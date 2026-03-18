package com.appact3344y.lifemanager.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.model.HabitModel;
import com.appact3344y.lifemanager.model.NoteModel;
import com.appact3344y.lifemanager.model.TaskModel;
import com.appact3344y.lifemanager.repository.LifeRepository;

public class DetailsActivity extends AppCompatActivity {

    private TextView tvHeader, tvTitle, tvSubtitle, tvDescription;
    private ImageButton btnBack;
    private Button btnEdit, btnDelete;
    private LifeRepository repository;

    private String type;
    private int id;
    private TaskModel task;
    private HabitModel habit;
    private NoteModel note;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        repository = new LifeRepository(getApplication());

        tvHeader = findViewById(R.id.tvDetailHeader);
        tvTitle = findViewById(R.id.tvDetailTitle);
        tvSubtitle = findViewById(R.id.tvDetailSubtitle);
        tvDescription = findViewById(R.id.tvDetailDescription);
        btnBack = findViewById(R.id.btnBack);
        btnEdit = findViewById(R.id.btnEditDetail);
        btnDelete = findViewById(R.id.btnDeleteDetail);

        type = getIntent().getStringExtra("type");
        id = getIntent().getIntExtra("id", -1);

        loadData();

        btnBack.setOnClickListener(v -> finish());
        btnDelete.setOnClickListener(v -> showDeleteConfirmation());
        btnEdit.setOnClickListener(v -> showEditDialog());
    }

    private void loadData() {
        if ("task".equals(type)) {
            repository.getAllTasks().observe(this, tasks -> {
                for (TaskModel t : tasks) {
                    if (t.getId() == id) {
                        task = t;
                        tvHeader.setText("Task Details");
                        tvTitle.setText(task.getTitle());
                        tvSubtitle.setText("Due: " + task.getDueTime());
                        tvDescription.setText(task.getDescription());
                        break;
                    }
                }
            });
        } else if ("habit".equals(type)) {
            repository.getAllHabits().observe(this, habits -> {
                for (HabitModel h : habits) {
                    if (h.getId() == id) {
                        habit = h;
                        tvHeader.setText("Habit Details");
                        tvTitle.setText(habit.getName());
                        tvSubtitle.setText("Streak: " + habit.getStreak() + " days");
                        tvDescription.setText("Category: " + habit.getCategory());
                        break;
                    }
                }
            });
        } else if ("note".equals(type)) {
            repository.getAllNotes().observe(this, notes -> {
                for (NoteModel n : notes) {
                    if (n.getId() == id) {
                        note = n;
                        tvHeader.setText("Note Details");
                        tvTitle.setText(note.getTitle());
                        tvSubtitle.setText("Created: " + note.getDateCreated());
                        tvDescription.setText(note.getDescription());
                        break;
                    }
                }
            });
        }
    }

    private void showDeleteConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Item")
                .setMessage("Are you sure you want to delete this permanently?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    if ("task".equals(type)) repository.deleteTask(task);
                    else if ("habit".equals(type)) repository.deleteHabit(habit);
                    else if ("note".equals(type)) repository.deleteNote(note);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditDialog() {
        if ("task".equals(type)) showTaskEditDialog();
        else if ("habit".equals(type)) showHabitEditDialog();
        else if ("note".equals(type)) showNoteEditDialog();
    }

    private void showTaskEditDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(view).create();
        ((TextView)view.findViewById(R.id.tvDialogTitle)).setText("Edit Task");
        EditText etTitle = view.findViewById(R.id.etTaskTitle);
        EditText etDesc = view.findViewById(R.id.etTaskDesc);
        EditText etTime = view.findViewById(R.id.etTaskTime);
        etTitle.setText(task.getTitle());
        etDesc.setText(task.getDescription());
        etTime.setText(task.getDueTime());
        view.findViewById(R.id.btnSaveTask).setOnClickListener(v -> {
            task.setTitle(etTitle.getText().toString());
            task.setDescription(etDesc.getText().toString());
            task.setDueTime(etTime.getText().toString());
            repository.updateTask(task);
            dialog.dismiss();
        });
        dialog.show();
    }

    private void showHabitEditDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_habit, null);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(view).create();
        ((TextView)view.findViewById(R.id.tvDialogTitle)).setText("Edit Habit");
        EditText etName = view.findViewById(R.id.etHabitName);
        EditText etCat = view.findViewById(R.id.etHabitCategory);
        etName.setText(habit.getName());
        etCat.setText(habit.getCategory());
        view.findViewById(R.id.btnSaveHabit).setOnClickListener(v -> {
            habit.setName(etName.getText().toString());
            habit.setCategory(etCat.getText().toString());
            repository.updateHabit(habit);
            dialog.dismiss();
        });
        dialog.show();
    }

    private void showNoteEditDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_note, null);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(view).create();
        ((TextView)view.findViewById(R.id.tvDialogTitle)).setText("Edit Note");
        EditText etTitle = view.findViewById(R.id.etNoteTitle);
        EditText etDesc = view.findViewById(R.id.etNoteDesc);
        etTitle.setText(note.getTitle());
        etDesc.setText(note.getDescription());
        view.findViewById(R.id.btnSaveNote).setOnClickListener(v -> {
            note.setTitle(etTitle.getText().toString());
            note.setDescription(etDesc.getText().toString());
            repository.updateNote(note);
            dialog.dismiss();
        });
        dialog.show();
    }
}
