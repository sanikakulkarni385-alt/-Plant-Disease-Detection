package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;

public class Dahlia_prevention extends AppCompatActivity {
    ImageView backarrow;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dahlia_prevention);
        backarrow = findViewById(R.id.backarrow);

        ArrayList<SlideModel> imageList = new ArrayList<>(); // Create image list


        imageList.add(new SlideModel(R.drawable.dahlia,null));
        imageList.add(new SlideModel(R.drawable.powdery,null));
        imageList.add(new SlideModel(R.drawable.verticillium,null));
        ImageSlider imageSlider = findViewById(R.id.image_slider);
        imageSlider.setImageList(imageList);


        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Dahlia_prevention.this,flowermainpage.class);
                startActivity(intent);
            }
        });
    }
}