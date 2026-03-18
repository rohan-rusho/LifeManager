package com.appact3344y.lifemanager.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.appact3344y.lifemanager.model.TaskModel;

import java.util.List;

@Dao
public interface TaskDao {
    @Insert
    void insert(TaskModel task);

    @Update
    void update(TaskModel task);

    @Delete
    void delete(TaskModel task);

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    LiveData<List<TaskModel>> getAllTasks();

    @Query("SELECT COUNT(*) FROM tasks WHERE completed = 1")
    LiveData<Integer> getCompletedCount();

    @Query("SELECT COUNT(*) FROM tasks")
    LiveData<Integer> getTotalCount();
}
