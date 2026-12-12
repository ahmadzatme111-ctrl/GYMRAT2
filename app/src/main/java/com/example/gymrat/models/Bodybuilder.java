package com.example.gymrat.models;

public class Bodybuilder {
    private String name;
    private int height; // cm
    private int weight; // kg
    private String goal;
    
    private BulkingPlan bulkingPlan;
    private WorkoutPlan workoutPlan;
    private DietPlan dietPlan;
    private MealPlan mealPlan;

    public Bodybuilder() {
        this.name = "";
        this.height = 175;
        this.weight = 75;
        this.goal = "Bulking";
        this.bulkingPlan = new BulkingPlan();
        this.workoutPlan = new WorkoutPlan();
        this.dietPlan = new DietPlan();
        this.mealPlan = new MealPlan();
    }

    public Bodybuilder(String name, int height, int weight, String goal) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.goal = goal;
        this.bulkingPlan = new BulkingPlan();
        this.workoutPlan = new WorkoutPlan();
        this.dietPlan = new DietPlan();
        this.mealPlan = new MealPlan();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public BulkingPlan getBulkingPlan() {
        if (bulkingPlan == null) bulkingPlan = new BulkingPlan();
        return bulkingPlan;
    }

    public void setBulkingPlan(BulkingPlan bulkingPlan) {
        this.bulkingPlan = bulkingPlan;
    }

    public WorkoutPlan getWorkoutPlan() {
        if (workoutPlan == null) workoutPlan = new WorkoutPlan();
        return workoutPlan;
    }

    public void setWorkoutPlan(WorkoutPlan workoutPlan) {
        this.workoutPlan = workoutPlan;
    }

    public DietPlan getDietPlan() {
        if (dietPlan == null) dietPlan = new DietPlan();
        return dietPlan;
    }

    public void setDietPlan(DietPlan dietPlan) {
        this.dietPlan = dietPlan;
    }

    public MealPlan getMealPlan() {
        if (mealPlan == null) mealPlan = new MealPlan();
        return mealPlan;
    }

    public void setMealPlan(MealPlan mealPlan) {
        this.mealPlan = mealPlan;
    }
}
