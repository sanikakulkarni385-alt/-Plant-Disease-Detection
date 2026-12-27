package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;

public class cabbageprevention extends AppCompatActivity {
    ImageView backarrow;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cabbageprevention);
        backarrow = findViewById(R.id.backarrow);

        ArrayList<SlideModel> imageList = new ArrayList<>(); // Create image list


        imageList.add(new SlideModel(R.drawable.cab,null));
        imageList.add(new SlideModel(R.drawable.br,null));
        imageList.add(new SlideModel(R.drawable.clubroot,null));
        ImageSlider imageSlider = findViewById(R.id.image_slider);
        imageSlider.setImageList(imageList);



        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(cabbageprevention.this,vegitablemainpg.class);
                startActivity(intent);
            }
        });
    }
}