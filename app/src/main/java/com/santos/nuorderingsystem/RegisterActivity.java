package com.santos.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etAddress;
    private EditText etEmail;
    private EditText etContactNo;
    private MaterialButton btnRegisterSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_register);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.registerMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupListeners();
    }

    private void initViews() {
        etFullName = findViewById(R.id.etFullName);
        etAddress = findViewById(R.id.etAddress);
        etEmail = findViewById(R.id.etEmail);
        etContactNo = findViewById(R.id.etContactNo);
        btnRegisterSubmit = findViewById(R.id.btnRegisterSubmit);
    }

    private void setupListeners() {
        if (btnRegisterSubmit != null) {
            btnRegisterSubmit.setOnClickListener(v -> validateAndRegister());
        }
    }

    public void onRegisterClick(View view) {
        validateAndRegister();
    }

    private void validateAndRegister() {
        String inputName = etFullName != null && etFullName.getText() != null
                ? etFullName.getText().toString().trim() : "";
        String inputAddress = etAddress != null && etAddress.getText() != null
                ? etAddress.getText().toString().trim() : "";
        String inputEmail = etEmail != null && etEmail.getText() != null
                ? etEmail.getText().toString().trim() : "";
        String inputContact = etContactNo != null && etContactNo.getText() != null
                ? etContactNo.getText().toString().trim() : "";

        String fullName = inputName.isEmpty() ? "Alecks Santos" : inputName;
        String address = inputAddress.isEmpty() ? "Pateros" : inputAddress;
        String email = inputEmail.isEmpty() ? "abcdefg@gmail.com" : inputEmail;
        String contactNo = inputContact.isEmpty() ? "09778996544" : inputContact;

        Intent intent = new Intent(RegisterActivity.this, ProfileActivity.class);
        intent.putExtra(ProfileActivity.EXTRA_FULL_NAME, fullName);
        intent.putExtra(ProfileActivity.EXTRA_ADDRESS, address);
        intent.putExtra(ProfileActivity.EXTRA_EMAIL, email);
        intent.putExtra(ProfileActivity.EXTRA_CONTACT_NO, contactNo);
        startActivity(intent);
    }
}
