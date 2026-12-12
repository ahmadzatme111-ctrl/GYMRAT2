package com.example.gymrat.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gymrat.databinding.FragmentBulkingPlanBinding;
import com.example.gymrat.models.BulkingPlan;

public class BulkingPlanFragment extends Fragment {

    private FragmentBulkingPlanBinding binding;
    private BulkingPlan pendingPlan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBulkingPlanBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (pendingPlan != null) {
            bindData(pendingPlan);
        }
    }

    public void setBulkingPlan(BulkingPlan plan) {
        this.pendingPlan = plan;
        if (binding != null) {
            bindData(plan);
        }
    }

    private void bindData(BulkingPlan plan) {
        if (plan == null || binding == null) return;
        binding.etSurplusCalories.setText(String.valueOf(plan.getSurplusCalories()));
        binding.etProteinTarget.setText(String.valueOf(plan.getProteinTarget()));
        binding.etShakeRecipes.setText(plan.getShakeRecipes() != null ? plan.getShakeRecipes() : "");
        binding.etDailyWaterIntake.setText(String.valueOf(plan.getDailyWaterIntake()));
        binding.etSleepHours.setText(String.valueOf(plan.getSleepHours()));
    }

    public int getSurplusCaloriesInput() {
        if (binding == null || binding.etSurplusCalories.getText() == null) return 500;
        try {
            return Integer.parseInt(binding.etSurplusCalories.getText().toString().trim());
        } catch (Exception e) {
            return 500;
        }
    }

    public double getProteinTargetInput() {
        if (binding == null || binding.etProteinTarget.getText() == null) return 180.0;
        try {
            return Double.parseDouble(binding.etProteinTarget.getText().toString().trim());
        } catch (Exception e) {
            return 180.0;
        }
    }

    public String getShakeRecipesInput() {
        if (binding == null || binding.etShakeRecipes.getText() == null) return "";
        return binding.etShakeRecipes.getText().toString().trim();
    }

    public double getDailyWaterIntakeInput() {
        if (binding == null || binding.etDailyWaterIntake.getText() == null) return 4.0;
        try {
            return Double.parseDouble(binding.etDailyWaterIntake.getText().toString().trim());
        } catch (Exception e) {
            return 4.0;
        }
    }

    public int getSleepHoursInput() {
        if (binding == null || binding.etSleepHours.getText() == null) return 8;
        try {
            return Integer.parseInt(binding.etSleepHours.getText().toString().trim());
        } catch (Exception e) {
            return 8;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
