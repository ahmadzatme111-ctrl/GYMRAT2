package com.example.gymrat;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.data.BodybuilderRepository;
import com.example.gymrat.databinding.ActivityWorkoutPlanBinding;
import com.example.gymrat.models.Bodybuilder;
import com.example.gymrat.models.WorkoutPlan;

public class WorkoutPlanActivity extends AppCompatActivity {

    private ActivityWorkoutPlanBinding binding;
    private AuthManager authManager;
    private BodybuilderRepository repository;
    private String currentUser;
    private Bodybuilder bodybuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWorkoutPlanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authManager = new AuthManager(this);
        currentUser = authManager.getCurrentUser();
        repository = new BodybuilderRepository(this);
        bodybuilder = repository.loadProfile(currentUser);

        setupToolbar();
        populateData();
        setupListeners();
    }

    private void setupToolbar() {
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void populateData() {
        if (bodybuilder == null) return;
        WorkoutPlan plan = bodybuilder.getWorkoutPlan();
        if (plan == null) return;

        binding.etWorkoutSplit.setText(plan.getWorkoutSplit() != null ? plan.getWorkoutSplit() : "");
        binding.etTrainingDays.setText(String.valueOf(plan.getTrainingDays()));
        binding.etTargetMuscle.setText(plan.getTargetMuscle() != null ? plan.getTargetMuscle() : "");
        binding.etPushDays.setText(String.valueOf(plan.getPushDays()));
        binding.etPullDays.setText(String.valueOf(plan.getPullDays()));
    }

    private void setupListeners() {
        binding.btnSave.setOnClickListener(v -> saveWorkoutPlan());
    }

    private void saveWorkoutPlan() {
        if (bodybuilder == null) return;

        String split = binding.etWorkoutSplit.getText() != null ? binding.etWorkoutSplit.getText().toString().trim() : "";
        int trainingDays = 5;
        String targetMuscle = binding.etTargetMuscle.getText() != null ? binding.etTargetMuscle.getText().toString().trim() : "";
        int pushDays = 2;
        int pullDays = 2;

        try {
            if (binding.etTrainingDays.getText() != null) {
                trainingDays = Integer.parseInt(binding.etTrainingDays.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etPushDays.getText() != null) {
                pushDays = Integer.parseInt(binding.etPushDays.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etPullDays.getText() != null) {
                pullDays = Integer.parseInt(binding.etPullDays.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        WorkoutPlan updatedPlan = new WorkoutPlan(split, trainingDays, targetMuscle, pushDays, pullDays);
        bodybuilder.setWorkoutPlan(updatedPlan);

        repository.saveProfile(currentUser, bodybuilder);
        Toast.makeText(this, "Workout Plan Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
