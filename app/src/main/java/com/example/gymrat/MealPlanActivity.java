package com.example.gymrat;

import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.data.BodybuilderRepository;
import com.example.gymrat.databinding.ActivityMealPlanBinding;
import com.example.gymrat.databinding.ItemMealBinding;
import com.example.gymrat.models.Bodybuilder;
import com.example.gymrat.models.Meal;
import com.example.gymrat.models.MealPlan;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class MealPlanActivity extends AppCompatActivity {

    private ActivityMealPlanBinding binding;
    private AuthManager authManager;
    private BodybuilderRepository repository;
    private String currentUser;
    private Bodybuilder bodybuilder;
    private List<Meal> currentMeals;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMealPlanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authManager = new AuthManager(this);
        currentUser = authManager.getCurrentUser();
        repository = new BodybuilderRepository(this);
        bodybuilder = repository.loadProfile(currentUser);

        setupToolbar();
        setupProgramType();
        renderMeals();
        setupListeners();
    }

    private void setupToolbar() {
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupProgramType() {
        if (bodybuilder == null) return;
        MealPlan plan = bodybuilder.getMealPlan();
        if ("Cutting".equalsIgnoreCase(plan.getProgramType())) {
            currentMeals = MealPlan.getDefaultCuttingMeals();
            setButtonActive(binding.btnProgramCutting, binding.btnProgramBulking);
        } else {
            currentMeals = MealPlan.getDefaultBulkingMeals();
            setButtonActive(binding.btnProgramBulking, binding.btnProgramCutting);
        }
    }

    private void setButtonActive(MaterialButton active, MaterialButton inactive) {
        active.setStrokeColorResource(R.color.primary);
        active.setTextColor(getColor(R.color.primary_light));
        inactive.setStrokeColorResource(R.color.card_stroke);
        inactive.setTextColor(getColor(R.color.text_secondary));
    }

    private void renderMeals() {
        binding.llMealsContainer.removeAllViews();
        if (currentMeals == null || currentMeals.isEmpty()) return;

        int totalCal = 0;
        double totalProtein = 0;
        double totalCarbs = 0;

        for (Meal meal : currentMeals) {
            totalCal += meal.getCalories();
            totalProtein += meal.getProtein();
            totalCarbs += meal.getCarbs();

            ItemMealBinding itemBinding = ItemMealBinding.inflate(getLayoutInflater(), binding.llMealsContainer, false);

            itemBinding.tvMealCategory.setText(meal.getCategory());
            itemBinding.tvMealName.setText(meal.getName());
            itemBinding.tvMealCalories.setText(meal.getCalories() + " kcal");
            itemBinding.tvMealDescription.setText(meal.getDescription());

            itemBinding.tvMealProtein.setText("Protein: " + meal.getProtein() + "g");
            itemBinding.tvMealCarbs.setText("Carbs: " + meal.getCarbs() + "g");
            itemBinding.tvMealFats.setText("Fats: " + meal.getFats() + "g");

            binding.llMealsContainer.addView(itemBinding.getRoot());
        }

        binding.tvTotalMealCalories.setText(totalCal + " kcal");
        binding.tvTotalMealProtein.setText(Math.round(totalProtein * 10.0) / 10.0 + "g");
        binding.tvTotalMealCarbs.setText(Math.round(totalCarbs * 10.0) / 10.0 + "g");
    }

    private void setupListeners() {
        binding.btnProgramBulking.setOnClickListener(v -> {
            setButtonActive(binding.btnProgramBulking, binding.btnProgramCutting);
            currentMeals = MealPlan.getDefaultBulkingMeals();
            if (bodybuilder != null && bodybuilder.getMealPlan() != null) {
                bodybuilder.getMealPlan().setProgramType("Bulking");
                repository.saveProfile(currentUser, bodybuilder);
            }
            renderMeals();
        });

        binding.btnProgramCutting.setOnClickListener(v -> {
            setButtonActive(binding.btnProgramCutting, binding.btnProgramBulking);
            currentMeals = MealPlan.getDefaultCuttingMeals();
            if (bodybuilder != null && bodybuilder.getMealPlan() != null) {
                bodybuilder.getMealPlan().setProgramType("Cutting");
                repository.saveProfile(currentUser, bodybuilder);
            }
            renderMeals();
        });

        binding.btnAddMeal.setOnClickListener(v -> showAddMealDialog());
    }

    private void showAddMealDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Custom Gym Rat Meal");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 20);

        final EditText etName = new EditText(this);
        etName.setHint("Meal Name (e.g. Protein Pancake)");
        layout.addView(etName);

        final EditText etCategory = new EditText(this);
        etCategory.setHint("Category (e.g. Breakfast, Snack)");
        layout.addView(etCategory);

        final EditText etCalories = new EditText(this);
        etCalories.setHint("Calories (kcal)");
        etCalories.setInputType(InputType.TYPE_CLASS_NUMBER);
        layout.addView(etCalories);

        final EditText etProtein = new EditText(this);
        etProtein.setHint("Protein (g)");
        etProtein.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        layout.addView(etProtein);

        builder.setView(layout);

        builder.setPositiveButton("Add Meal", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            if (name.isEmpty()) name = "Custom Protein Meal";
            if (category.isEmpty()) category = "Snack";

            int cal = 450;
            double pro = 35.0;
            try { cal = Integer.parseInt(etCalories.getText().toString().trim()); } catch (Exception ignored) {}
            try { pro = Double.parseDouble(etProtein.getText().toString().trim()); } catch (Exception ignored) {}

            Meal newMeal = new Meal("custom_" + System.currentTimeMillis(), name, category, cal, pro, 40.0, 10.0, "Custom user added anabolic meal.");
            currentMeals.add(newMeal);
            renderMeals();
            Toast.makeText(this, "Custom Meal Added!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
