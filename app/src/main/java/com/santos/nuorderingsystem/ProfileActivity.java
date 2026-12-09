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

public class ProfileActivity extends AppCompatActivity {

    public static final String EXTRA_FULL_NAME = "EXTRA_FULL_NAME";
    public static final String EXTRA_ADDRESS = "EXTRA_ADDRESS";
    public static final String EXTRA_EMAIL = "EXTRA_EMAIL";
    public static final String EXTRA_CONTACT_NO = "EXTRA_CONTACT_NO";

    private TextView tvProfileFullName;
    private TextView tvProfileAddress;
    private TextView tvProfileEmail;
    private TextView tvProfileContactNo;
    private MaterialButton btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profileMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        displayProfileData();
        setupListeners();
    }

    private void initViews() {
        tvProfileFullName = findViewById(R.id.tvProfileFullName);
        tvProfileAddress = findViewById(R.id.tvProfileAddress);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvProfileContactNo = findViewById(R.id.tvProfileContactNo);
        btnConfirm = findViewById(R.id.btnConfirm);
    }

    private void displayProfileData() {
        Intent intent = getIntent();
        if (intent != null) {
            String fullName = intent.getStringExtra(EXTRA_FULL_NAME);
            String address = intent.getStringExtra(EXTRA_ADDRESS);
            String email = intent.getStringExtra(EXTRA_EMAIL);
            String contactNo = intent.getStringExtra(EXTRA_CONTACT_NO);

            if (tvProfileFullName != null) {
                tvProfileFullName.setText(fullName != null && !fullName.isEmpty() ? fullName : "Alecks Santos");
            }
            if (tvProfileAddress != null) {
                tvProfileAddress.setText(address != null && !address.isEmpty() ? address : "Pateros");
            }
            if (tvProfileEmail != null) {
                tvProfileEmail.setText(email != null && !email.isEmpty() ? email : "abcdefg@gmail.com");
            }
            if (tvProfileContactNo != null) {
                tvProfileContactNo.setText(contactNo != null && !contactNo.isEmpty() ? contactNo : "09778996544");
            }
        }
    }

    private void setupListeners() {
        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(v -> goToConfirmationScreen());
        }
    }

    public void onConfirmClick(View view) {
        goToConfirmationScreen();
    }

    private void goToConfirmationScreen() {
        String name = tvProfileFullName != null && tvProfileFullName.getText() != null
                ? tvProfileFullName.getText().toString() : "Juan Dela Cruz";

        Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
        intent.putExtra(ConfirmationActivity.EXTRA_NAME, name);
        startActivity(intent);
    }
}
