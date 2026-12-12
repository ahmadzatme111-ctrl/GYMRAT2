package com.example.gymrat.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gymrat.databinding.FragmentBodybuilderInfoBinding;
import com.example.gymrat.models.Bodybuilder;

public class BodybuilderInfoFragment extends Fragment {

    private FragmentBodybuilderInfoBinding binding;
    private Bodybuilder pendingBodybuilder;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBodybuilderInfoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (pendingBodybuilder != null) {
            bindData(pendingBodybuilder);
        }
    }

    public void setProfile(Bodybuilder bodybuilder) {
        this.pendingBodybuilder = bodybuilder;
        if (binding != null) {
            bindData(bodybuilder);
        }
    }

    private void bindData(Bodybuilder b) {
        if (b == null || binding == null) return;
        binding.etName.setText(b.getName() != null ? b.getName() : "");
        binding.etHeight.setText(String.valueOf(b.getHeight()));
        binding.etWeight.setText(String.valueOf(b.getWeight()));
        binding.etGoal.setText(b.getGoal() != null ? b.getGoal() : "");
    }

    public String getNameInput() {
        if (binding == null || binding.etName.getText() == null) return "";
        return binding.etName.getText().toString().trim();
    }

    public int getHeightInput() {
        if (binding == null || binding.etHeight.getText() == null) return 180;
        try {
            return Integer.parseInt(binding.etHeight.getText().toString().trim());
        } catch (Exception e) {
            return 180;
        }
    }

    public int getWeightInput() {
        if (binding == null || binding.etWeight.getText() == null) return 80;
        try {
            return Integer.parseInt(binding.etWeight.getText().toString().trim());
        } catch (Exception e) {
            return 80;
        }
    }

    public String getGoalInput() {
        if (binding == null || binding.etGoal.getText() == null) return "Bulking";
        return binding.etGoal.getText().toString().trim();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
