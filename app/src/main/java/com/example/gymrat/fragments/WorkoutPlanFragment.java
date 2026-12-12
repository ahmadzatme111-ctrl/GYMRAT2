package com.example.gymrat.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gymrat.databinding.FragmentWorkoutPlanBinding;
import com.example.gymrat.models.WorkoutPlan;

public class WorkoutPlanFragment extends Fragment {

    private FragmentWorkoutPlanBinding binding;
    private WorkoutPlan pendingPlan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentWorkoutPlanBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (pendingPlan != null) {
            bindData(pendingPlan);
        }
    }

    public void setWorkoutPlan(WorkoutPlan plan) {
        this.pendingPlan = plan;
        if (binding != null) {
            bindData(plan);
        }
    }

    private void bindData(WorkoutPlan plan) {
        if (plan == null || binding == null) return;
        binding.etWorkoutSplit.setText(plan.getWorkoutSplit() != null ? plan.getWorkoutSplit() : "");
        binding.etTrainingDays.setText(String.valueOf(plan.getTrainingDays()));
        binding.etTargetMuscle.setText(plan.getTargetMuscle() != null ? plan.getTargetMuscle() : "");
        binding.etPushDays.setText(String.valueOf(plan.getPushDays()));
        binding.etPullDays.setText(String.valueOf(plan.getPullDays()));
    }

    public String getWorkoutSplitInput() {
        if (binding == null || binding.etWorkoutSplit.getText() == null) return "";
        return binding.etWorkoutSplit.getText().toString().trim();
    }

    public int getTrainingDaysInput() {
        if (binding == null || binding.etTrainingDays.getText() == null) return 5;
        try {
            return Integer.parseInt(binding.etTrainingDays.getText().toString().trim());
        } catch (Exception e) {
            return 5;
        }
    }

    public String getTargetMuscleInput() {
        if (binding == null || binding.etTargetMuscle.getText() == null) return "";
        return binding.etTargetMuscle.getText().toString().trim();
    }

    public int getPushDaysInput() {
        if (binding == null || binding.etPushDays.getText() == null) return 2;
        try {
            return Integer.parseInt(binding.etPushDays.getText().toString().trim());
        } catch (Exception e) {
            return 2;
        }
    }

    public int getPullDaysInput() {
        if (binding == null || binding.etPullDays.getText() == null) return 2;
        try {
            return Integer.parseInt(binding.etPullDays.getText().toString().trim());
        } catch (Exception e) {
            return 2;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
