package com.gdsc.model;

public class Workshop {
    private int id;
    private String title;
    private String speaker;
    private String date;

    public Workshop(int id, String title, String speaker, String date) {
        this.id = id;
        this.title = title;
        this.speaker = speaker;
        this.date = date;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getSpeaker() { return speaker; }
    public String getDate() { return date; }
}
