package com.example.gymrat.models;

public class BulkingPlan {
    private int surplusCalories;
    private double proteinTarget;
    private String shakeRecipes;
    private double dailyWaterIntake;
    private int sleepHours;

    public BulkingPlan() {
        this.surplusCalories = 500;
        this.proteinTarget = 180.0;
        this.shakeRecipes = "Oatmeal + Whey + Peanut Butter + Banana Shake";
        this.dailyWaterIntake = 4.0;
        this.sleepHours = 8;
    }

    public BulkingPlan(int surplusCalories, double proteinTarget, String shakeRecipes, double dailyWaterIntake, int sleepHours) {
        this.surplusCalories = surplusCalories;
        this.proteinTarget = proteinTarget;
        this.shakeRecipes = shakeRecipes;
        this.dailyWaterIntake = dailyWaterIntake;
        this.sleepHours = sleepHours;
    }

    public int getSurplusCalories() {
        return surplusCalories;
    }

    public void setSurplusCalories(int surplusCalories) {
        this.surplusCalories = surplusCalories;
    }

    public double getProteinTarget() {
        return proteinTarget;
    }

    public void setProteinTarget(double proteinTarget) {
        this.proteinTarget = proteinTarget;
    }

    public String getShakeRecipes() {
        return shakeRecipes;
    }

    public void setShakeRecipes(String shakeRecipes) {
        this.shakeRecipes = shakeRecipes;
    }

    public double getDailyWaterIntake() {
        return dailyWaterIntake;
    }

    public void setDailyWaterIntake(double dailyWaterIntake) {
        this.dailyWaterIntake = dailyWaterIntake;
    }

    public int getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(int sleepHours) {
        this.sleepHours = sleepHours;
    }
}
