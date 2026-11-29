package com.example.assignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistrationDetails extends AppCompatActivity {

    private ImageView backImage;

    private TextView username;

    private TextView regNo;

    private TextView course;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_details);

        backImage = findViewById(R.id.imgBack);

        username = findViewById(R.id.tvName);

        regNo = findViewById(R.id.tvRegNumber);

        course = findViewById(R.id.tvCourseSelected);

        Intent intent = getIntent();

        username.setText(intent.getStringExtra("username"));

        regNo.setText(intent.getStringExtra("regNo"));

        course.setText(intent.getStringExtra("course"));

        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
}