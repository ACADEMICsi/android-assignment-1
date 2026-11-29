package com.example.assignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ColorActivity extends AppCompatActivity {

    private AppCompatButton redButton;

    private AppCompatButton greenButton;

    private AppCompatButton blueButton;

    private ImageView backImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color);

        backImage = findViewById(R.id.imgBack);

        redButton = findViewById(R.id.redButton);

        greenButton = findViewById(R.id.greenButton);

        blueButton = findViewById(R.id.blueButton);

        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        redButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ColorActivity.this, ColorPicker.class);

                intent.putExtra("color","Red");

                startActivity(intent);
            }
        });

        greenButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ColorActivity.this, ColorPicker.class);

                intent.putExtra("color","Green");

                startActivity(intent);
            }
        });

        blueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ColorActivity.this, ColorPicker.class);

                intent.putExtra("color","Blue");

                startActivity(intent);
            }
        });

    }
}