package com.appact3344y.lifemanager.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.appact3344y.lifemanager.model.HabitModel;
import com.appact3344y.lifemanager.model.NoteModel;
import com.appact3344y.lifemanager.model.TaskModel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {TaskModel.class, HabitModel.class, NoteModel.class}, version = 1, exportSchema = false)
public abstract class LifeDatabase extends RoomDatabase {
    public abstract TaskDao taskDao();
    public abstract HabitDao habitDao();
    public abstract NoteDao noteDao();

    private static volatile LifeDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static LifeDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (LifeDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    LifeDatabase.class, "life_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
