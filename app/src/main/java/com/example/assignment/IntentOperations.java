package com.example.assignment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class IntentOperations extends AppCompatActivity {

    private AppCompatButton openWebsite;

    private AppCompatButton launchPhoneDial;

    private AppCompatButton shareText;

    private AppCompatButton sendEmail;

    private EditText inputInformation;

    private ImageView backImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent_operations);

        openWebsite = findViewById(R.id.btnOpenWebsite);
        launchPhoneDial = findViewById(R.id.btnDialPhone);
        shareText = findViewById(R.id.btnShareText);
        sendEmail = findViewById(R.id.btnSendEmail);
        inputInformation = findViewById(R.id.etInput);

        backImage = findViewById(R.id.imgBack);

        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        openWebsite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = inputInformation.getText().toString().trim();

                if(!url.startsWith("http://") && !url.startsWith("https://")){
                    url = "https://"+url;
                }
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
        });

        launchPhoneDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phone = inputInformation.getText().toString().trim();

                Intent intent = new Intent(Intent.ACTION_DIAL,Uri.parse("tel:" + phone));

                startActivity(intent);
            }
        });

        shareText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = inputInformation.getText().toString().trim();

                Intent intent = new Intent(Intent.ACTION_SEND);

                intent.setType("text/plain");

                intent.putExtra(Intent.EXTRA_TEXT,text);

                startActivity(Intent.createChooser(intent,"Share via"));
            }
        });

        sendEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = inputInformation.getText().toString().trim();

                Intent intent = new Intent(Intent.ACTION_SENDTO);

                intent.setData(Uri.parse("mailto:dannyelias751@gmail.com"));

                intent.putExtra(Intent.EXTRA_SUBJECT,"Hello from my App");

                intent.putExtra(Intent.EXTRA_TEXT,email);

                startActivity(intent);
            }
        });
    }
}