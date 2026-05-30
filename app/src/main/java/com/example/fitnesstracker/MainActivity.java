package com.example.fitnesstracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fitnesstracker.database.DatabaseHelper;
import com.example.fitnesstracker.models.Workout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private TextView tvTodayCalories, tvTodayMinutes, tvWorkoutCount, tvWelcome;
    private ProgressBar progressCalories, progressMinutes;
    private ListView listView;
    private Button btnAddWorkout;
    private List<Workout> workoutList;
    private static final int CALORIES_GOAL = 500;
    private static final int MINUTES_GOAL = 30;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText("Welcome Elias Zananiri!");
        
        dbHelper = new DatabaseHelper(this);
        tvTodayCalories = findViewById(R.id.tvTodayCalories);
        tvTodayMinutes = findViewById(R.id.tvTodayMinutes);
        tvWorkoutCount = findViewById(R.id.tvWorkoutCount);
        progressCalories = findViewById(R.id.progressCalories);
        progressMinutes = findViewById(R.id.progressMinutes);
        listView = findViewById(R.id.listView);
        btnAddWorkout = findViewById(R.id.btnAddWorkout);
        
        btnAddWorkout.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddWorkoutActivity.class));
        });
        
        loadDashboard();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadDashboard();
    }
    
    private void loadDashboard() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        int todayCalories = dbHelper.getTotalCaloriesByDate(today);
        int todayMinutes = dbHelper.getTotalMinutesByDate(today);
        
        tvTodayCalories.setText(todayCalories + " / " + CALORIES_GOAL + " cal");
        tvTodayMinutes.setText(todayMinutes + " / " + MINUTES_GOAL + " min");
        
        progressCalories.setMax(CALORIES_GOAL);
        progressCalories.setProgress(todayCalories > CALORIES_GOAL ? CALORIES_GOAL : todayCalories);
        progressMinutes.setMax(MINUTES_GOAL);
        progressMinutes.setProgress(todayMinutes > MINUTES_GOAL ? MINUTES_GOAL : todayMinutes);
        
        workoutList = dbHelper.getAllWorkouts();
        tvWorkoutCount.setText("Total Workouts: " + workoutList.size());
        
        ArrayList<String> workoutStrings = new ArrayList<>();
        for (Workout w : workoutList) {
            workoutStrings.add(w.getType() + " - " + w.getDuration() + " min - " + w.getCalories() + " cal - " + w.getDate());
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, workoutStrings);
        listView.setAdapter(adapter);
    }
}
