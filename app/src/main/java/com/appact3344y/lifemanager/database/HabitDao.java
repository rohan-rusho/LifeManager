package com.appact3344y.lifemanager.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.appact3344y.lifemanager.model.HabitModel;

import java.util.List;

@Dao
public interface HabitDao {
    @Insert
    void insert(HabitModel habit);

    @Update
    void update(HabitModel habit);

    @Delete
    void delete(HabitModel habit);

    @Query("SELECT * FROM habits ORDER BY id DESC")
    LiveData<List<HabitModel>> getAllHabits();
}
