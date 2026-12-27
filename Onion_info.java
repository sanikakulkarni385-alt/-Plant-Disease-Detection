package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class Onion_info extends AppCompatActivity {
    ImageView backarrow;
    Button prevention;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onion_info);

        backarrow = findViewById(R.id.backarrow);
        prevention = findViewById(R.id.b1);

        prevention.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Onion_info.this,Onion_prevention.class);
                startActivity(intent);
            }
        });


        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Onion_info.this,plantlibrary.class);
                startActivity(intent);
            }
        });
    }
}