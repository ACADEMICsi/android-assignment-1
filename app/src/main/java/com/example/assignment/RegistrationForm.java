package com.example.assignment;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class RegistrationForm extends AppCompatActivity {

    private EditText name;

    private EditText reg;

    private Spinner courses;

    private AppCompatButton button;

    private ArrayList<String> coursesAvailable = new ArrayList<>();

    private ImageView backImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_form);

        coursesAvailable.add("Select course");
        coursesAvailable.add("Computer Science");
        coursesAvailable.add("Software Engineering");
        coursesAvailable.add("Information System");

        name = findViewById(R.id.edtName);

        reg = findViewById(R.id.edtRegNo);

        courses = findViewById(R.id.spinnerCourse);

        button = findViewById(R.id.submitButton);

        backImage = findViewById(R.id.imgBack);

        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = name.getText().toString().trim();

                String regNo = reg.getText().toString().trim();

                String course = courses.getSelectedItem().toString();

                if(username.isEmpty()){
                    Snackbar snackbar = Snackbar.make(v,"Username cannot be empty",Snackbar.LENGTH_SHORT);

                    snackbar.setBackgroundTint(Color.parseColor("#ED4337"));

                    snackbar.setTextColor(Color.WHITE);

                    snackbar.show();
                }
                else if(regNo.isEmpty()){
                    Snackbar snackbar = Snackbar.make(v,"Registration number cannot be empty",Snackbar.LENGTH_SHORT);

                    snackbar.setBackgroundTint(Color.RED);

                    snackbar.setTextColor(Color.WHITE);

                    snackbar.show();
                }
                else if(course.equals("Select course") ){
                    Snackbar snackbar = Snackbar.make(v,"Please select a course",Snackbar.LENGTH_SHORT);

                    snackbar.setBackgroundTint(Color.RED);

                    snackbar.setTextColor(Color.WHITE);

                    snackbar.show();
                }
                else{
                    Snackbar snackbar = Snackbar.make(v,"Successful submitted",Snackbar.LENGTH_SHORT);

                    snackbar.setBackgroundTint(Color.parseColor("#28A745"));

                    snackbar.setTextColor(Color.WHITE);

                    snackbar.show();

                    Intent intent = new Intent(RegistrationForm.this, RegistrationDetails.class);

                    intent.putExtra("username",username);

                    intent.putExtra("regNo",regNo);

                    intent.putExtra("course",course);

                    startActivity(intent);
                }
            }
        });

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                coursesAvailable
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        courses.setAdapter(adapter);

    }
}