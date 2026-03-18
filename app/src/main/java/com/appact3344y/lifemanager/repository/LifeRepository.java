package com.appact3344y.lifemanager.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.appact3344y.lifemanager.database.HabitDao;
import com.appact3344y.lifemanager.database.LifeDatabase;
import com.appact3344y.lifemanager.database.NoteDao;
import com.appact3344y.lifemanager.database.TaskDao;
import com.appact3344y.lifemanager.model.HabitModel;
import com.appact3344y.lifemanager.model.NoteModel;
import com.appact3344y.lifemanager.model.TaskModel;

import java.util.List;

public class LifeRepository {
    private final TaskDao taskDao;
    private final HabitDao habitDao;
    private final NoteDao noteDao;
    private final LiveData<List<TaskModel>> allTasks;
    private final LiveData<List<HabitModel>> allHabits;
    private final LiveData<List<NoteModel>> allNotes;

    public LifeRepository(Application application) {
        LifeDatabase db = LifeDatabase.getDatabase(application);
        taskDao = db.taskDao();
        habitDao = db.habitDao();
        noteDao = db.noteDao();
        allTasks = taskDao.getAllTasks();
        allHabits = habitDao.getAllHabits();
        allNotes = noteDao.getAllNotes();
    }

    public LiveData<List<TaskModel>> getAllTasks() { return allTasks; }
    public void insertTask(TaskModel task) {
        LifeDatabase.databaseWriteExecutor.execute(() -> taskDao.insert(task));
    }
    public void updateTask(TaskModel task) {
        LifeDatabase.databaseWriteExecutor.execute(() -> taskDao.update(task));
    }
    public void deleteTask(TaskModel task) {
        LifeDatabase.databaseWriteExecutor.execute(() -> taskDao.delete(task));
    }
    public LiveData<Integer> getCompletedTaskCount() { return taskDao.getCompletedCount(); }
    public LiveData<Integer> getTotalTaskCount() { return taskDao.getTotalCount(); }

    public LiveData<List<HabitModel>> getAllHabits() { return allHabits; }
    public void insertHabit(HabitModel habit) {
        LifeDatabase.databaseWriteExecutor.execute(() -> habitDao.insert(habit));
    }
    public void updateHabit(HabitModel habit) {
        LifeDatabase.databaseWriteExecutor.execute(() -> habitDao.update(habit));
    }
    public void deleteHabit(HabitModel habit) {
        LifeDatabase.databaseWriteExecutor.execute(() -> habitDao.delete(habit));
    }

    public LiveData<List<NoteModel>> getAllNotes() { return allNotes; }
    public void insertNote(NoteModel note) {
        LifeDatabase.databaseWriteExecutor.execute(() -> noteDao.insert(note));
    }
    public void updateNote(NoteModel note) {
        LifeDatabase.databaseWriteExecutor.execute(() -> noteDao.update(note));
    }
    public void deleteNote(NoteModel note) {
        LifeDatabase.databaseWriteExecutor.execute(() -> noteDao.delete(note));
    }
}
