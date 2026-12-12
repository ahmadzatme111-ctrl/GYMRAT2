package com.example.gymrat.models;

public class DietPlan {
    private int calories;
    private double protein;
    private double carbs;
    private double fats;

    public DietPlan() {
        this.calories = 3000;
        this.protein = 180.0;
        this.carbs = 350.0;
        this.fats = 80.0;
    }

    public DietPlan(int calories, double protein, double carbs, double fats) {
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    public double getFats() {
        return fats;
    }

    public void setFats(double fats) {
        this.fats = fats;
    }
}
