package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.annotation.SuppressLint;
import android.widget.ImageView;

public class fruitsmainpage extends AppCompatActivity {
    Button b1,b2,b3,b4,b5,b6,b7;
    ImageView backarrow;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fruitsmainpage);
        b1 = (findViewById(R.id.but));
        b2 = (findViewById(R.id.bu1));
        b3 = (findViewById(R.id.bu2));
        b4 = (findViewById(R.id.bu3));
        b5 = (findViewById(R.id.bu4));
        b6 = (findViewById(R.id.bu5));
        b7 = (findViewById(R.id.bu6));
        backarrow = findViewById(R.id.backarrow);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,apple.class);
                startActivity(intent);
            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,orange.class);
                startActivity(intent);
            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,strawberry.class);
                startActivity(intent);
            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,chikoo.class);
                startActivity(intent);
            }
        });

        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,Watermelon_info.class);
                startActivity(intent);
            }
        });
        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,Grapes_info.class);
                startActivity(intent);
            }
        });
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(fruitsmainpage.this,Papaya_info.class);
                startActivity(intent);
            }
        });


        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(fruitsmainpage.this,plantlibrary.class);
                startActivity(intent);
            }
        });
    }
}