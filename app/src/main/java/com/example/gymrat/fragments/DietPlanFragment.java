package com.example.gymrat.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gymrat.databinding.FragmentDietPlanBinding;
import com.example.gymrat.models.DietPlan;

public class DietPlanFragment extends Fragment {

    private FragmentDietPlanBinding binding;
    private DietPlan pendingPlan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDietPlanBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (pendingPlan != null) {
            bindData(pendingPlan);
        }
    }

    public void setDietPlan(DietPlan plan) {
        this.pendingPlan = plan;
        if (binding != null) {
            bindData(plan);
        }
    }

    private void bindData(DietPlan plan) {
        if (plan == null || binding == null) return;
        binding.etCalories.setText(String.valueOf(plan.getCalories()));
        binding.etProtein.setText(String.valueOf(plan.getProtein()));
        binding.etCarbs.setText(String.valueOf(plan.getCarbs()));
        binding.etFats.setText(String.valueOf(plan.getFats()));
    }

    public int getCaloriesInput() {
        if (binding == null || binding.etCalories.getText() == null) return 3000;
        try {
            return Integer.parseInt(binding.etCalories.getText().toString().trim());
        } catch (Exception e) {
            return 3000;
        }
    }

    public double getProteinInput() {
        if (binding == null || binding.etProtein.getText() == null) return 180.0;
        try {
            return Double.parseDouble(binding.etProtein.getText().toString().trim());
        } catch (Exception e) {
            return 180.0;
        }
    }

    public double getCarbsInput() {
        if (binding == null || binding.etCarbs.getText() == null) return 350.0;
        try {
            return Double.parseDouble(binding.etCarbs.getText().toString().trim());
        } catch (Exception e) {
            return 350.0;
        }
    }

    public double getFatsInput() {
        if (binding == null || binding.etFats.getText() == null) return 80.0;
        try {
            return Double.parseDouble(binding.etFats.getText().toString().trim());
        } catch (Exception e) {
            return 80.0;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
