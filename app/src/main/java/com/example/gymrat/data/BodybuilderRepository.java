package com.example.gymrat.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.gymrat.models.Bodybuilder;
import com.example.gymrat.models.BulkingPlan;
import com.example.gymrat.models.DietPlan;
import com.example.gymrat.models.MealPlan;
import com.example.gymrat.models.WorkoutPlan;

public class BodybuilderRepository {
    private static final String PREF_NAME = "gymrat_bodybuilder_prefs";
    private final SharedPreferences prefs;

    public BodybuilderRepository(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    private String getKey(String username, String field) {
        return username + "_" + field;
    }

    public Bodybuilder loadProfile(String username) {
        String safeUser = (username != null) ? username : "default_user";

        Bodybuilder bodybuilder = new Bodybuilder();
        bodybuilder.setName(prefs.getString(getKey(safeUser, "name"), safeUser));
        bodybuilder.setHeight(prefs.getInt(getKey(safeUser, "height"), 180));
        bodybuilder.setWeight(prefs.getInt(getKey(safeUser, "weight"), 80));
        bodybuilder.setGoal(prefs.getString(getKey(safeUser, "goal"), "Bulking"));

        // Bulking Plan
        BulkingPlan bulkingPlan = new BulkingPlan(
                prefs.getInt(getKey(safeUser, "bulk_surplus"), 500),
                Double.longBitsToDouble(prefs.getLong(getKey(safeUser, "bulk_protein"), Double.doubleToLongBits(180.0))),
                prefs.getString(getKey(safeUser, "bulk_shakes"), "Oatmeal, Whey, Peanut Butter & Banana Shake"),
                Double.longBitsToDouble(prefs.getLong(getKey(safeUser, "bulk_water"), Double.doubleToLongBits(4.0))),
                prefs.getInt(getKey(safeUser, "bulk_sleep"), 8)
        );
        bodybuilder.setBulkingPlan(bulkingPlan);

        // Workout Plan
        WorkoutPlan workoutPlan = new WorkoutPlan(
                prefs.getString(getKey(safeUser, "workout_split"), "Push / Pull / Legs"),
                prefs.getInt(getKey(safeUser, "workout_days"), 5),
                prefs.getString(getKey(safeUser, "workout_target"), "Hypertrophy - Chest & Back Focus"),
                prefs.getInt(getKey(safeUser, "workout_push"), 2),
                prefs.getInt(getKey(safeUser, "workout_pull"), 2)
        );
        bodybuilder.setWorkoutPlan(workoutPlan);

        // Diet Plan
        DietPlan dietPlan = new DietPlan(
                prefs.getInt(getKey(safeUser, "diet_calories"), 3000),
                Double.longBitsToDouble(prefs.getLong(getKey(safeUser, "diet_protein"), Double.doubleToLongBits(180.0))),
                Double.longBitsToDouble(prefs.getLong(getKey(safeUser, "diet_carbs"), Double.doubleToLongBits(350.0))),
                Double.longBitsToDouble(prefs.getLong(getKey(safeUser, "diet_fats"), Double.doubleToLongBits(80.0)))
        );
        bodybuilder.setDietPlan(dietPlan);

        // Meal Plan
        String programType = prefs.getString(getKey(safeUser, "meal_program"), bodybuilder.getGoal());
        MealPlan mealPlan = new MealPlan(programType, null);
        bodybuilder.setMealPlan(mealPlan);

        return bodybuilder;
    }

    public void saveProfile(String username, Bodybuilder bodybuilder) {
        if (username == null || bodybuilder == null) return;

        SharedPreferences.Editor editor = prefs.edit();

        editor.putString(getKey(username, "name"), bodybuilder.getName());
        editor.putInt(getKey(username, "height"), bodybuilder.getHeight());
        editor.putInt(getKey(username, "weight"), bodybuilder.getWeight());
        editor.putString(getKey(username, "goal"), bodybuilder.getGoal());

        // Bulking Plan
        BulkingPlan bulking = bodybuilder.getBulkingPlan();
        editor.putInt(getKey(username, "bulk_surplus"), bulking.getSurplusCalories());
        editor.putLong(getKey(username, "bulk_protein"), Double.doubleToLongBits(bulking.getProteinTarget()));
        editor.putString(getKey(username, "bulk_shakes"), bulking.getShakeRecipes());
        editor.putLong(getKey(username, "bulk_water"), Double.doubleToLongBits(bulking.getDailyWaterIntake()));
        editor.putInt(getKey(username, "bulk_sleep"), bulking.getSleepHours());

        // Workout Plan
        WorkoutPlan workout = bodybuilder.getWorkoutPlan();
        editor.putString(getKey(username, "workout_split"), workout.getWorkoutSplit());
        editor.putInt(getKey(username, "workout_days"), workout.getTrainingDays());
        editor.putString(getKey(username, "workout_target"), workout.getTargetMuscle());
        editor.putInt(getKey(username, "workout_push"), workout.getPushDays());
        editor.putInt(getKey(username, "workout_pull"), workout.getPullDays());

        // Diet Plan
        DietPlan diet = bodybuilder.getDietPlan();
        editor.putInt(getKey(username, "diet_calories"), diet.getCalories());
        editor.putLong(getKey(username, "diet_protein"), Double.doubleToLongBits(diet.getProtein()));
        editor.putLong(getKey(username, "diet_carbs"), Double.doubleToLongBits(diet.getCarbs()));
        editor.putLong(getKey(username, "diet_fats"), Double.doubleToLongBits(diet.getFats()));

        // Meal Plan
        if (bodybuilder.getMealPlan() != null) {
            editor.putString(getKey(username, "meal_program"), bodybuilder.getMealPlan().getProgramType());
        }

        editor.apply();
    }
}
