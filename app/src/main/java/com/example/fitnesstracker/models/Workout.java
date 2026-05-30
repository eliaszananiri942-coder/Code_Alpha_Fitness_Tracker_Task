package com.example.fitnesstracker.models;

public class Workout {
    private int id, duration, calories;
    private String type, date;
    
    public Workout(int id, String type, int duration, int calories, String date) {
        this.id = id; this.type = type; this.duration = duration;
        this.calories = calories; this.date = date;
    }
    
    public int getId() { return id; }
    public String getType() { return type; }
    public int getDuration() { return duration; }
    public int getCalories() { return calories; }
    public String getDate() { return date; }
}
