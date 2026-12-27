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

public class Papaya_prevention extends AppCompatActivity {
    ImageView backarrow;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_papaya_prevention);

        backarrow = findViewById(R.id.backarrow);

        ArrayList<SlideModel> imageList = new ArrayList<>(); // Create image list


        imageList.add(new SlideModel(R.drawable.papaya,null));
        imageList.add(new SlideModel(R.drawable.ringspotviru,null));
        imageList.add(new SlideModel(R.drawable.clubroot,null));


        ImageSlider imageSlider = findViewById(R.id.image_slider);
        imageSlider.setImageList(imageList);


        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Papaya_prevention.this,fruitsmainpage.class);
                startActivity(intent);
            }
        });
    }
}