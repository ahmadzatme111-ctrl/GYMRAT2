package com.example.gymrat.models;

public class WorkoutPlan {
    private String workoutSplit;
    private int trainingDays;
    private String targetMuscle;
    private int pushDays;
    private int pullDays;

    public WorkoutPlan() {
        this.workoutSplit = "Push / Pull / Legs";
        this.trainingDays = 5;
        this.targetMuscle = "Hypertrophy - Chest & Back";
        this.pushDays = 2;
        this.pullDays = 2;
    }

    public WorkoutPlan(String workoutSplit, int trainingDays, String targetMuscle, int pushDays, int pullDays) {
        this.workoutSplit = workoutSplit;
        this.trainingDays = trainingDays;
        this.targetMuscle = targetMuscle;
        this.pushDays = pushDays;
        this.pullDays = pullDays;
    }

    public String getWorkoutSplit() {
        return workoutSplit;
    }

    public void setWorkoutSplit(String workoutSplit) {
        this.workoutSplit = workoutSplit;
    }

    public int getTrainingDays() {
        return trainingDays;
    }

    public void setTrainingDays(int trainingDays) {
        this.trainingDays = trainingDays;
    }

    public String getTargetMuscle() {
        return targetMuscle;
    }

    public void setTargetMuscle(String targetMuscle) {
        this.targetMuscle = targetMuscle;
    }

    public int getPushDays() {
        return pushDays;
    }

    public void setPushDays(int pushDays) {
        this.pushDays = pushDays;
    }

    public int getPullDays() {
        return pullDays;
    }

    public void setPullDays(int pullDays) {
        this.pullDays = pullDays;
    }
}
