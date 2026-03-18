package com.appact3344y.lifemanager.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.appact3344y.lifemanager.model.NoteModel;

import java.util.List;

@Dao
public interface NoteDao {
    @Insert
    void insert(NoteModel note);

    @Update
    void update(NoteModel note);

    @Delete
    void delete(NoteModel note);

    @Query("SELECT * FROM notes ORDER BY id DESC")
    LiveData<List<NoteModel>> getAllNotes();
}
