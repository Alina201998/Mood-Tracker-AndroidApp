package com.example.moodtrackerapp;

public class Mood {                                //holds entry from DB

    private int id;
    private String date;
    private String mood;
    private String note;

    public Mood(int id, String date, String mood, String note) {
        this.id = id;
        this.date = date;
        this.mood = mood;
        this.note = note;
    }

    public int getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public String getMood() {
        return mood;
    }

    public String getNote() {
        return note;
    }
}

