package com.santos.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class ConfirmationActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "EXTRA_NAME";

    private TextView tvConfirmationName;
    private MaterialButton btnHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_confirmation);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.confirmationMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        displayData();
        setupListeners();
    }

    private void initViews() {
        tvConfirmationName = findViewById(R.id.tvConfirmationName);
        btnHome = findViewById(R.id.btnHome);
    }

    private void displayData() {
        Intent intent = getIntent();
        if (intent != null) {
            String name = intent.getStringExtra(EXTRA_NAME);
            if (tvConfirmationName != null) {
                tvConfirmationName.setText(name != null && !name.isEmpty() ? name : "Juan Dela Cruz");
            }
        }
    }

    private void setupListeners() {
        if (btnHome != null) {
            btnHome.setOnClickListener(v -> goHome());
        }
    }

    public void onHomeClick(View view) {
        goHome();
    }

    private void goHome() {
        Intent intent = new Intent(ConfirmationActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
