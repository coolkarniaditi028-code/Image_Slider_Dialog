package com.example.image_slider_dialog;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnShowDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShowDialog = findViewById(R.id.btnShowDialog);

        btnShowDialog.setOnClickListener(v -> {

            int[] images = {
                    R.drawable.image1,
                    R.drawable.image2,
                    R.drawable.image3
            };

            ImageSliderDialog dialog = new ImageSliderDialog(
                    MainActivity.this,
                    images,
                    2000,     // 2 seconds
                    true      // repeat images
            );

            dialog.show();
        });
    }
}