package com.example.profilemaster;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.profilemaster.model.User;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etFirstName, etLastName, etAge, etEmail;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etAge = findViewById(R.id.etAge);
        etEmail = findViewById(R.id.etEmail);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void setupListeners() {
        btnSubmit.setOnClickListener(view -> {
            String firstName = etFirstName.getText() != null ? etFirstName.getText().toString().trim() : "";
            String lastName = etLastName.getText() != null ? etLastName.getText().toString().trim() : "";
            String age = etAge.getText() != null ? etAge.getText().toString().trim() : "";
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";

            if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()) {
                Toast.makeText(MainActivity.this, "لطفا همه فیلدها را پر کنید", Toast.LENGTH_SHORT).show();
            } else {
                User user = new User(firstName, lastName, age, email);
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("USER_DATA", user);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }
}