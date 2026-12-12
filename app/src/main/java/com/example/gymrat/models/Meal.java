package com.example.gymrat.models;

public class Meal {
    private String id;
    private String name;
    private String category; // Breakfast, Lunch, Post-Workout, Dinner, Snack
    private int calories;
    private double protein;
    private double carbs;
    private double fats;
    private String description;

    public Meal() {}

    public Meal(String id, String name, String category, int calories, double protein, double carbs, double fats, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public double getProtein() { return protein; }
    public void setProtein(double protein) { this.protein = protein; }

    public double getCarbs() { return carbs; }
    public void setCarbs(double carbs) { this.carbs = carbs; }

    public double getFats() { return fats; }
    public void setFats(double fats) { this.fats = fats; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
