package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {

    private Button buttonToggleText;
    private ImageButton buttonToggleImage;
    private TextView textViewTitle;
    private TextView textViewName;
    private ImageView imageView;
    private boolean isTextVisible = true;
    private boolean isImageVisible = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        buttonToggleText = findViewById(R.id.buttonToggleText);
        buttonToggleImage = findViewById(R.id.buttonToggleImage);
        textViewTitle = findViewById(R.id.textViewTitle);
        textViewName = findViewById(R.id.textViewName);
        imageView = findViewById(R.id.imageView);


        buttonToggleText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isTextVisible) {

                    textViewTitle.setVisibility(View.INVISIBLE);
                    textViewName.setVisibility(View.INVISIBLE);
                    buttonToggleText.setText("Раскрыть надпись");
                } else {

                    textViewTitle.setVisibility(View.VISIBLE);
                    textViewName.setVisibility(View.VISIBLE);
                    buttonToggleText.setText("Скрыть надпись");
                }
                isTextVisible = !isTextVisible;
            }
        });


        buttonToggleImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isImageVisible) {

                    imageView.setVisibility(View.INVISIBLE);
                    buttonToggleImage.setBackgroundColor(Color.GRAY);
                } else {

                    imageView.setVisibility(View.VISIBLE);
                    buttonToggleImage.setBackgroundColor(Color.argb(0, 255, 255, 255));
                }
                isImageVisible = !isImageVisible;
            }
        });
    }
}