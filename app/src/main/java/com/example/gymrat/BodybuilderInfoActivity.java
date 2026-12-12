package com.example.gymrat;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.data.BodybuilderRepository;
import com.example.gymrat.databinding.ActivityBodybuilderInfoBinding;
import com.example.gymrat.models.Bodybuilder;

public class BodybuilderInfoActivity extends AppCompatActivity {

    private ActivityBodybuilderInfoBinding binding;
    private AuthManager authManager;
    private BodybuilderRepository repository;
    private String currentUser;
    private Bodybuilder bodybuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBodybuilderInfoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authManager = new AuthManager(this);
        currentUser = authManager.getCurrentUser();
        repository = new BodybuilderRepository(this);
        bodybuilder = repository.loadProfile(currentUser);

        setupToolbar();
        populateData();
        setupListeners();
    }

    private void setupToolbar() {
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void populateData() {
        if (bodybuilder == null) return;
        binding.etName.setText(bodybuilder.getName() != null ? bodybuilder.getName() : "");
        binding.etHeight.setText(String.valueOf(bodybuilder.getHeight()));
        binding.etWeight.setText(String.valueOf(bodybuilder.getWeight()));
        binding.etGoal.setText(bodybuilder.getGoal() != null ? bodybuilder.getGoal() : "");
    }

    private void setupListeners() {
        binding.btnSave.setOnClickListener(v -> saveProfile());
    }

    private void saveProfile() {
        if (bodybuilder == null) return;

        String name = binding.etName.getText() != null ? binding.etName.getText().toString().trim() : "";
        int height = 180;
        int weight = 80;
        try {
            if (binding.etHeight.getText() != null) {
                height = Integer.parseInt(binding.etHeight.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        try {
            if (binding.etWeight.getText() != null) {
                weight = Integer.parseInt(binding.etWeight.getText().toString().trim());
            }
        } catch (Exception ignored) {}

        String goal = binding.etGoal.getText() != null ? binding.etGoal.getText().toString().trim() : "Bulking";

        bodybuilder.setName(name);
        bodybuilder.setHeight(height);
        bodybuilder.setWeight(weight);
        bodybuilder.setGoal(goal);

        repository.saveProfile(currentUser, bodybuilder);
        Toast.makeText(this, "Bodybuilder Profile Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
