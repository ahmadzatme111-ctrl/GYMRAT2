package com.example.gymrat.models;

import java.util.ArrayList;
import java.util.List;

public class MealPlan {
    private String programType; // Bulking, Cutting, Maintenance
    private List<Meal> meals;

    public MealPlan() {
        this.programType = "Bulking";
        this.meals = getDefaultBulkingMeals();
    }

    public MealPlan(String programType, List<Meal> meals) {
        this.programType = programType;
        this.meals = meals != null ? meals : getDefaultBulkingMeals();
    }

    public static List<Meal> getDefaultBulkingMeals() {
        List<Meal> list = new ArrayList<>();
        list.add(new Meal("m1", "Power Protein Oats & Eggs", "Breakfast", 650, 45.0, 75.0, 18.0,
                "100g Rolled Oats, 4 Whole Eggs, 1 tbsp Honey, 30g Almonds. High complex carbs to fuel morning workouts."));
        list.add(new Meal("m2", "Bulking Chicken Rice & Avocado", "Lunch", 800, 60.0, 90.0, 22.0,
                "250g Chicken Breast, 2 Cups Jasmine Rice, 1/2 Avocado, Steamed Broccoli with Olive Oil drizzle."));
        list.add(new Meal("m3", "Anabolic Mass Gainer Shake", "Post-Workout", 850, 55.0, 110.0, 20.0,
                "2 Scoops Whey Protein, 100g Oat Flour, 2 tbsp Peanut Butter, 1 Banana, 400ml Whole Milk. Fast absorbing post-workout recovery."));
        list.add(new Meal("m4", "Ribeye Steak & Sweet Potato", "Dinner", 750, 55.0, 65.0, 28.0,
                "220g Lean Steak, 300g Baked Sweet Potato, Grilled Asparagus with Butter."));
        list.add(new Meal("m5", "Casein Nighttime Protein Bowl", "Snack", 400, 35.0, 25.0, 12.0,
                "250g Greek Yogurt / Cottage Cheese, 1 Scoop Casein Protein, Handful of Walberries & Walnuts. Slow-digesting nocturnal amino acid supply."));
        return list;
    }

    public static List<Meal> getDefaultCuttingMeals() {
        List<Meal> list = new ArrayList<>();
        list.add(new Meal("c1", "Egg White & Spinach Omelet", "Breakfast", 350, 40.0, 15.0, 8.0,
                "6 Egg Whites, 1 Whole Egg, Spinach, Mushrooms, Tomatoes, 1 Slice Whole Grain Toast."));
        list.add(new Meal("c2", "Lean Turkey & Quinoa Bowl", "Lunch", 500, 50.0, 45.0, 10.0,
                "200g Ground Turkey, 1 Cup Quinoa, Mixed Greens with Lemon juice Dressing."));
        list.add(new Meal("c3", "Whey Isolate & Rice Cakes", "Post-Workout", 300, 40.0, 30.0, 2.0,
                "2 Scoops Whey Protein Isolate mixed in cold water, 3 Plain Rice Cakes. Zero fat post-workout pump."));
        list.add(new Meal("c4", "Baked White Fish & Veggies", "Dinner", 400, 48.0, 20.0, 8.0,
                "250g Cod/Tilapia, Roasted Zucchini, Bell Peppers and Green Beans."));
        return list;
    }

    public String getProgramType() { return programType; }
    public void setProgramType(String programType) { this.programType = programType; }

    public List<Meal> getMeals() {
        if (meals == null) meals = getDefaultBulkingMeals();
        return meals;
    }
    public void setMeals(List<Meal> meals) { this.meals = meals; }
}
