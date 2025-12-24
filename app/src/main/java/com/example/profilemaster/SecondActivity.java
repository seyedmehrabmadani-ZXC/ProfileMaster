package com.example.profilemaster;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.profilemaster.model.User;

public class SecondActivity extends AppCompatActivity {

    private TextView tvFullName, tvEmail, tvAge;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        initViews();
        retrieveData();
    }

    private void initViews() {
        tvFullName = findViewById(R.id.tvFullName);
        tvEmail = findViewById(R.id.tvEmail);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());
    }

    private void retrieveData() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("USER_DATA")) {
            User user = (User) intent.getSerializableExtra("USER_DATA");

            if (user != null) {
                tvFullName.setText(user.getFirstName() + " " + user.getLastName());
                tvEmail.setText(user.getEmail());
                tvAge.setText(user.getAge() + " سال");
            }
        }
    }
}