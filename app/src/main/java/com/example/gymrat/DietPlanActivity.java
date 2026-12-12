package com.example.gymrat;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.data.BodybuilderRepository;
import com.example.gymrat.databinding.ActivityDietPlanBinding;
import com.example.gymrat.models.Bodybuilder;
import com.example.gymrat.models.DietPlan;

public class DietPlanActivity extends AppCompatActivity {

    private ActivityDietPlanBinding binding;
    private AuthManager authManager;
    private BodybuilderRepository repository;
    private String currentUser;
    private Bodybuilder bodybuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDietPlanBinding.inflate(getLayoutInflater());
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
        DietPlan plan = bodybuilder.getDietPlan();
        if (plan == null) return;

        binding.etCalories.setText(String.valueOf(plan.getCalories()));
        binding.etProtein.setText(String.valueOf(plan.getProtein()));
        binding.etCarbs.setText(String.valueOf(plan.getCarbs()));
        binding.etFats.setText(String.valueOf(plan.getFats()));
    }

    private void setupListeners() {
        binding.btnSave.setOnClickListener(v -> saveDietPlan());
    }

    private void saveDietPlan() {
        if (bodybuilder == null) return;

        int calories = 3000;
        double protein = 180.0;
        double carbs = 350.0;
        double fats = 80.0;

        try {
            if (binding.etCalories.getText() != null) {
                calories = Integer.parseInt(binding.etCalories.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etProtein.getText() != null) {
                protein = Double.parseDouble(binding.etProtein.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etCarbs.getText() != null) {
                carbs = Double.parseDouble(binding.etCarbs.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etFats.getText() != null) {
                fats = Double.parseDouble(binding.etFats.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        DietPlan updatedPlan = new DietPlan(calories, protein, carbs, fats);
        bodybuilder.setDietPlan(updatedPlan);

        repository.saveProfile(currentUser, bodybuilder);
        Toast.makeText(this, "Diet Plan Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
