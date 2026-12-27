package com.example.mainpage2;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;



public class camera extends AppCompatActivity {
    private static final int CAMERA_REQ_CODE = 100;
    private static final int CAMERA_PERMISSION_REQUEST = 200;
    private ImageView imageView;
    private TextView resultText;
    ImageView img;
    Button captureButton;
    Button detectButton;
    private Bitmap capturedBitmap = null;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        img = findViewById(R.id.img);
        resultText = findViewById(R.id.resultText);
        captureButton = findViewById(R.id.captureButton);
        detectButton = findViewById(R.id.detectButton);

        captureButton.setOnClickListener(v -> checkCameraPermission());
        detectButton.setOnClickListener(v -> {
            if (capturedBitmap != null) {
                detectDisease(capturedBitmap);
            } else {
                resultText.setText("Capture an image first.");
            }
        });
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_REQUEST);
        } else {
            openCamera();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void openCamera() {
        Intent icamera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(icamera, CAMERA_REQ_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CAMERA_REQ_CODE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            capturedBitmap = (Bitmap) extras.get("data");
            img.setImageBitmap(capturedBitmap);
            resultText.setText("");
        }
    }

    private void detectDisease(Bitmap bitmap) {
        if (bitmap == null) {
            resultText.setText("Error: Bitmap is null.");
            return;
        }

        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int totalPixels = width * height;
        int yellowPixels = 0;
        int brownPixels = 0;
        int blackPixels = 0;
        int plantPixels = 0;

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                int pixel = bitmap.getPixel(x, y);
                int red = (pixel >> 16) & 0xff;
                int green = (pixel >> 8) & 0xff;
                int blue = pixel & 0xff;

                if (red > 50 || green > 50 || blue > 50) {
                    plantPixels++;
                }

                if (isYellow(red, green, blue)) {
                    yellowPixels++;
                } else if (isBrown(red, green, blue)) {
                    brownPixels++;
                } else if (isBlack(red, green, blue)) {
                    blackPixels++;
                }
            }
        }

        float plantRatio = (float) plantPixels / totalPixels;

        if (plantRatio < 0.1) {
            resultText.setText("No plant detected.");
            return;
        }

        float yellowRatio = (float) yellowPixels / totalPixels * 100;
        float brownRatio = (float) brownPixels / totalPixels * 100;
        float blackRatio = (float) blackPixels / totalPixels * 100;

        String diseaseResult = "";

        if (yellowRatio > 20) {
            diseaseResult += "Disease Detected: Possible Nutrient Deficiency (Yellowing)\n";
        }
        if (brownRatio > 20) {
            diseaseResult += "Disease Detected: Possible Fungal Infection (Brown Spots)\n";
        }
        if (blackRatio > 10) {
            diseaseResult += "Disease Detected: Possible Bacterial or Rot Infection (Black Spots)\n";
        }

        if (yellowRatio > 25 && brownRatio > 15) {
            diseaseResult += "Disease Detected: Possible Hibiscus Wilt (Yellowing + Brown Spots)\n";
        }
        if (blackRatio > 10) {
            diseaseResult += "Disease Detected: Possible Severe Wilt or Root Rot (Blackened Areas)\n";
        }

        if (diseaseResult.isEmpty()) {
            diseaseResult = "No significant disease detected.";
        }

        resultText.setText(diseaseResult);
    }

    private boolean isYellow(int red, int green, int blue) {
        return (red > 180 && green > 180 && blue < 100);
    }

    private boolean isBrown(int red, int green, int blue) {
        return (red > 120 && green > 80 && blue < 80);
    }

    private boolean isBlack(int red, int green, int blue) {
        return (red < 50 && green < 50 && blue < 50);
    }
}




