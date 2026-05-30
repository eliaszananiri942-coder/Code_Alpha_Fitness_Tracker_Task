package com.example.fitnesstracker.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.fitnesstracker.models.Workout;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "fitness.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_WORKOUTS = "workouts";
    
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_WORKOUTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "type TEXT, " +
                "duration INTEGER, " +
                "calories INTEGER, " +
                "date TEXT)";
        db.execSQL(createTable);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WORKOUTS);
        onCreate(db);
    }
    
    public boolean addWorkout(String type, int duration, int calories, String date) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("type", type);
        values.put("duration", duration);
        values.put("calories", calories);
        values.put("date", date);
        long result = db.insert(TABLE_WORKOUTS, null, values);
        db.close();
        return result != -1;
    }
    
    public List<Workout> getAllWorkouts() {
        List<Workout> workouts = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_WORKOUTS + " ORDER BY date DESC", null);
        if (cursor.moveToFirst()) {
            do {
                workouts.add(new Workout(
                    cursor.getInt(0), cursor.getString(1),
                    cursor.getInt(2), cursor.getInt(3), cursor.getString(4)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return workouts;
    }
    
    public List<Workout> getWorkoutsByDate(String date) {
        List<Workout> workouts = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_WORKOUTS + " WHERE date = ?", new String[]{date});
        if (cursor.moveToFirst()) {
            do {
                workouts.add(new Workout(
                    cursor.getInt(0), cursor.getString(1),
                    cursor.getInt(2), cursor.getInt(3), cursor.getString(4)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return workouts;
    }
    
    public int getTotalCaloriesByDate(String date) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(calories) FROM " + TABLE_WORKOUTS + " WHERE date = ?", new String[]{date});
        int total = 0;
        if (cursor.moveToFirst() && cursor.getInt(0) > 0) total = cursor.getInt(0);
        cursor.close();
        db.close();
        return total;
    }
    
    public int getTotalMinutesByDate(String date) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(duration) FROM " + TABLE_WORKOUTS + " WHERE date = ?", new String[]{date});
        int total = 0;
        if (cursor.moveToFirst() && cursor.getInt(0) > 0) total = cursor.getInt(0);
        cursor.close();
        db.close();
        return total;
    }
}
