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
import com.appact3344y.lifemanager.adapter.NoteAdapter;
import com.appact3344y.lifemanager.model.NoteModel;
import com.appact3344y.lifemanager.repository.LifeRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class NotesFragment extends Fragment implements NoteAdapter.OnNoteClickListener {

    private RecyclerView rvNotes;
    private NoteAdapter adapter;
    private LifeRepository repository;
    private FloatingActionButton fabAddNote;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notes, container, false);

        rvNotes = view.findViewById(R.id.rvNotes);
        fabAddNote = view.findViewById(R.id.fabAddNote);

        rvNotes.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new NoteAdapter();
        adapter.setOnNoteClickListener(this);
        rvNotes.setAdapter(adapter);

        repository = new LifeRepository(requireActivity().getApplication());
        repository.getAllNotes().observe(getViewLifecycleOwner(), notes -> {
            adapter.setNotes(notes);
        });

        // Ensure FAB listener is set
        fabAddNote.setOnClickListener(v -> showNoteDialog());

        return view;
    }

    private void showNoteDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_note, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        EditText etTitle = dialogView.findViewById(R.id.etNoteTitle);
        EditText etDesc = dialogView.findViewById(R.id.etNoteDesc);
        Button btnSave = dialogView.findViewById(R.id.btnSaveNote);

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(getContext(), "Title is required", Toast.LENGTH_SHORT).show();
                return;
            }

            String date = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(new Date());
            repository.insertNote(new NoteModel(title, desc, date));
            dialog.dismiss();
        });

        dialog.show();
    }

    @Override
    public void onNoteClick(NoteModel note) {
        Intent intent = new Intent(getContext(), DetailsActivity.class);
        intent.putExtra("type", "note");
        intent.putExtra("id", note.getId());
        startActivity(intent);
    }

    @Override
    public void onNoteLongClick(NoteModel note) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Note")
                .setMessage("Are you sure?")
                .setPositiveButton("Delete", (dialog, which) -> repository.deleteNote(note))
                .setNegativeButton("Cancel", null)
                .show();
    }
}
