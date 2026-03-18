package com.appact3344y.lifemanager.model;

public class ActivityModel {
    private String title;
    private String subtitle;
    private String time;
    private int iconRes;
    private String type;
    private int id;

    public ActivityModel(String title, String subtitle, String time, int iconRes, String type, int id) {
        this.title = title;
        this.subtitle = subtitle;
        this.time = time;
        this.iconRes = iconRes;
        this.type = type;
        this.id = id;
    }

    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public String getTime() { return time; }
    public int getIconRes() { return iconRes; }
    public String getType() { return type; }
    public int getId() { return id; }
}
