package com.example.gymrat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.data.BodybuilderRepository;
import com.example.gymrat.databinding.ActivityMainBinding;
import com.example.gymrat.models.Bodybuilder;
import com.example.gymrat.models.BulkingPlan;
import com.example.gymrat.models.DietPlan;
import com.example.gymrat.models.MealPlan;
import com.example.gymrat.models.WorkoutPlan;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private AuthManager authManager;
    private BodybuilderRepository repository;
    private String currentUser;
    private Bodybuilder currentBodybuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        authManager = new AuthManager(this);

        if (!authManager.isLoggedIn()) {
            startLoginActivity();
            return;
        }

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        currentUser = authManager.getCurrentUser();
        repository = new BodybuilderRepository(this);

        setupHeader();
        setupNavigationCards();
        setupSmartPlanButton();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (authManager != null && authManager.isLoggedIn()) {
            updateDashboardSummary();
        }
    }

    private void setupHeader() {
        if (currentUser != null) {
            binding.tvHeaderUser.setText(currentUser);
        }
        binding.btnLogout.setOnClickListener(v -> {
            authManager.logout();
            Toast.makeText(this, "Signed out", Toast.LENGTH_SHORT).show();
            startLoginActivity();
        });
    }

    private void updateDashboardSummary() {
        currentBodybuilder = repository.loadProfile(currentUser);
        if (currentBodybuilder != null) {
            String athleteName = currentBodybuilder.getName().isEmpty() ? currentUser : currentBodybuilder.getName();
            int height = currentBodybuilder.getHeight();
            int weight = currentBodybuilder.getWeight();
            String goal = currentBodybuilder.getGoal();

            double heightM = height / 100.0;
            double bmi = heightM > 0 ? (weight / (heightM * heightM)) : 22.0;
            String bmiText = "BMI: " + Math.round(bmi * 10.0) / 10.0;
            binding.tvBmiBadge.setText(bmiText);

            String summary = "Athlete: " + athleteName
                    + "  |  Height: " + height + "cm"
                    + "  |  Weight: " + weight + "kg"
                    + "\nGoal: " + goal + " Program";
            binding.tvSummaryDetails.setText(summary);

            // Calculate Analytics Stats
            int tdee = (int) (weight * 24 * 1.35) + (currentBodybuilder.getBulkingPlan() != null ? currentBodybuilder.getBulkingPlan().getSurplusCalories() : 500);
            double protein = currentBodybuilder.getBulkingPlan() != null ? currentBodybuilder.getBulkingPlan().getProteinTarget() : (weight * 2.2);
            double water = currentBodybuilder.getBulkingPlan() != null ? currentBodybuilder.getBulkingPlan().getDailyWaterIntake() : (weight * 0.05);

            binding.tvStatTdee.setText(tdee + " kcal");
            binding.tvStatProtein.setText(Math.round(protein * 10.0) / 10.0 + " g");
            binding.tvStatWater.setText(Math.round(water * 10.0) / 10.0 + " L");
        }
    }

    private void setupNavigationCards() {
        // Page 1: Bodybuilder Profile Page
        binding.cardPageProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BodybuilderInfoActivity.class);
            startActivity(intent);
        });

        // Page 2: Bulking Plan Page
        binding.cardPageBulking.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BulkingPlanActivity.class);
            startActivity(intent);
        });

        // Page 3: Meal Program & Recipes Page (New!)
        binding.cardPageMeals.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MealPlanActivity.class);
            startActivity(intent);
        });

        // Page 4: Workout Plan Page
        binding.cardPageWorkout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WorkoutPlanActivity.class);
            startActivity(intent);
        });

        // Page 5: Diet Plan Page
        binding.cardPageDiet.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DietPlanActivity.class);
            startActivity(intent);
        });
    }

    private void setupSmartPlanButton() {
        binding.btnGeneratePlan.setOnClickListener(v -> {
            if (currentBodybuilder == null) {
                currentBodybuilder = repository.loadProfile(currentUser);
            }
            int weight = currentBodybuilder.getWeight();

            // Calculate smart Bulking Plan
            int surplus = 500;
            double proteinTarget = Math.round(weight * 2.2 * 10.0) / 10.0;
            String shake = "Monster Mass Shake: 100g Oats, 2 scoops Whey, 2 tbsp Peanut Butter, 1 Banana, 400ml Whole Milk";
            double water = Math.round(weight * 0.05 * 10.0) / 10.0;
            int sleep = 8;
            BulkingPlan smartBulk = new BulkingPlan(surplus, proteinTarget, shake, water, sleep);
            currentBodybuilder.setBulkingPlan(smartBulk);

            // Calculate smart Workout Plan
            WorkoutPlan smartWorkout = new WorkoutPlan("Push / Pull / Legs (PPL)", 5, "Chest, Back & Legs Hypertrophy Focus", 2, 2);
            currentBodybuilder.setWorkoutPlan(smartWorkout);

            // Calculate smart Diet Plan
            int bmr = (int) (weight * 24 * 1.35);
            int totalCalories = bmr + surplus;
            double fats = Math.round(weight * 1.0 * 10.0) / 10.0;
            double carbs = Math.round(((totalCalories - (proteinTarget * 4 + fats * 9)) / 4.0) * 10.0) / 10.0;
            DietPlan smartDiet = new DietPlan(totalCalories, proteinTarget, carbs, fats);
            currentBodybuilder.setDietPlan(smartDiet);

            // Set Meal Plan
            MealPlan smartMeal = new MealPlan(currentBodybuilder.getGoal(), null);
            currentBodybuilder.setMealPlan(smartMeal);

            repository.saveProfile(currentUser, currentBodybuilder);
            updateDashboardSummary();

            Toast.makeText(this, "Smart Bulking, Meals, Workout & Diet plans generated!", Toast.LENGTH_LONG).show();
        });
    }

    private void startLoginActivity() {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
