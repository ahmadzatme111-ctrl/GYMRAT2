package com.example.gymrat;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.data.BodybuilderRepository;
import com.example.gymrat.databinding.ActivityBulkingPlanBinding;
import com.example.gymrat.models.Bodybuilder;
import com.example.gymrat.models.BulkingPlan;

public class BulkingPlanActivity extends AppCompatActivity {

    private ActivityBulkingPlanBinding binding;
    private AuthManager authManager;
    private BodybuilderRepository repository;
    private String currentUser;
    private Bodybuilder bodybuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBulkingPlanBinding.inflate(getLayoutInflater());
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
        BulkingPlan plan = bodybuilder.getBulkingPlan();
        if (plan == null) return;

        binding.etSurplusCalories.setText(String.valueOf(plan.getSurplusCalories()));
        binding.etProteinTarget.setText(String.valueOf(plan.getProteinTarget()));
        binding.etShakeRecipes.setText(plan.getShakeRecipes() != null ? plan.getShakeRecipes() : "");
        binding.etDailyWaterIntake.setText(String.valueOf(plan.getDailyWaterIntake()));
        binding.etSleepHours.setText(String.valueOf(plan.getSleepHours()));
    }

    private void setupListeners() {
        binding.btnSave.setOnClickListener(v -> saveBulkingPlan());
    }

    private void saveBulkingPlan() {
        if (bodybuilder == null) return;

        int surplus = 500;
        double protein = 180.0;
        String shake = binding.etShakeRecipes.getText() != null ? binding.etShakeRecipes.getText().toString().trim() : "";
        double water = 4.0;
        int sleep = 8;

        try {
            if (binding.etSurplusCalories.getText() != null) {
                surplus = Integer.parseInt(binding.etSurplusCalories.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etProteinTarget.getText() != null) {
                protein = Double.parseDouble(binding.etProteinTarget.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etDailyWaterIntake.getText() != null) {
                water = Double.parseDouble(binding.etDailyWaterIntake.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etSleepHours.getText() != null) {
                sleep = Integer.parseInt(binding.etSleepHours.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        BulkingPlan updatedPlan = new BulkingPlan(surplus, protein, shake, water, sleep);
        bodybuilder.setBulkingPlan(updatedPlan);

        repository.saveProfile(currentUser, bodybuilder);
        Toast.makeText(this, "Bulking Plan Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
