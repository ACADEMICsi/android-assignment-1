package com.example.assignment;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class ColorPicker extends AppCompatActivity {

    private ImageView backImage;

    private TextView colorSelected;

    private AppCompatButton btnPick;

    private RelativeLayout main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color_picker);

        main = findViewById(R.id.main);

        backImage = findViewById(R.id.imgBack);

        btnPick = findViewById(R.id.btnPickColor);

        colorSelected = findViewById(R.id.colorPicker);

        Intent intent = getIntent();

        String color = intent.getStringExtra("color");

        if(color != null){
            colorSelected.setText(color);
            switch (color) {
                case "Green":
                    main.setBackgroundColor(Color.parseColor("#2BC532"));
                    break;
                case "Red":
                    main.setBackgroundColor(Color.parseColor("#FF0000"));
                    break;
                case "Blue":
                    main.setBackgroundColor(Color.parseColor("#003CFF"));
                    break;
            }

        }

        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnPick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ColorPicker.this, ColorActivity.class);

                startActivity(intent);
            }
        });
    }
}