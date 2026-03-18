package com.appact3344y.lifemanager.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "habits")
public class HabitModel {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String category;
    private int streak;
    private long lastCompletedDate;

    public HabitModel(String name, String category, int streak, long lastCompletedDate) {
        this.name = name;
        this.category = category;
        this.streak = streak;
        this.lastCompletedDate = lastCompletedDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getStreak() { return streak; }
    public void setStreak(int streak) { this.streak = streak; }
    public long getLastCompletedDate() { return lastCompletedDate; }
    public void setLastCompletedDate(long lastCompletedDate) { this.lastCompletedDate = lastCompletedDate; }
}
