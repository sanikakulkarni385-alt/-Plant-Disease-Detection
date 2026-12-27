package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.widget.Button;
import android.view.View;
import android.content.Intent;

import android.os.Bundle;
import android.widget.ImageView;

public class vegitablemainpg extends AppCompatActivity {
    Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b10;
    ImageView backarrow;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vegitablemainpg);
        b1 = (findViewById(R.id.but));
        b2 = (findViewById(R.id.bu1));
        b3 = (findViewById(R.id.bu2));
        b4 = (findViewById(R.id.bu3));
        b5 = (findViewById(R.id.bu4));
        b6 = (findViewById(R.id.bu5));
        b7 = (findViewById(R.id.bu6));
        b8 = (findViewById(R.id.bu7));
        b9 = (findViewById(R.id.bu8));
        b10 = (findViewById(R.id.bu9));



        backarrow = findViewById(R.id.backarrow);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,cabbage.class);
                startActivity(intent);
            }
        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,capsicum.class);
                startActivity(intent);

            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,ladyfingure.class);
                startActivity(intent);

            }
        });

        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,drumstick.class);
                startActivity(intent);

            }
        });

        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,Tomato.class);
                startActivity(intent);
            }
        });

        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,Potato_info.class);
                startActivity(intent);

            }
        });
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,Onion_info.class);
                startActivity(intent);

            }
        });

        b8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,Lettuce_info.class);
                startActivity(intent);

            }
        });
        b9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,Garlic_info.class);
                startActivity(intent);

            }
        });
        b10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(vegitablemainpg.this,Carrot_info.class);
                startActivity(intent);

            }
        });






        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(vegitablemainpg.this,plantlibrary.class);
                startActivity(intent);
            }
        });
    }
}