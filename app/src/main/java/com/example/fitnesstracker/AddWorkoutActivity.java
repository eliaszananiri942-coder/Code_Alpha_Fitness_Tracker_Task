package com.example.fitnesstracker;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fitnesstracker.database.DatabaseHelper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddWorkoutActivity extends AppCompatActivity {
    private EditText etDuration, etCalories;
    private Spinner spinnerType;
    private Button btnSave;
    private DatabaseHelper dbHelper;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_workout);
        
        dbHelper = new DatabaseHelper(this);
        spinnerType = findViewById(R.id.spinnerType);
        etDuration = findViewById(R.id.etDuration);
        etCalories = findViewById(R.id.etCalories);
        btnSave = findViewById(R.id.btnSave);
        
        String[] workoutTypes = {"Running", "Walking", "Cycling", "Swimming", "Gym", "Yoga"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, workoutTypes);
        spinnerType.setAdapter(adapter);
        
        btnSave.setOnClickListener(v -> {
            String type = spinnerType.getSelectedItem().toString();
            String durationStr = etDuration.getText().toString();
            String caloriesStr = etCalories.getText().toString();
            
            if (durationStr.isEmpty() || caloriesStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            
            int duration = Integer.parseInt(durationStr);
            int calories = Integer.parseInt(caloriesStr);
            String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            
            if (dbHelper.addWorkout(type, duration, calories, date)) {
                Toast.makeText(this, "Workout added!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error adding workout", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
