package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Bajri_info extends AppCompatActivity {
    Button b1,backarrow;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bajri_info);
        b1=findViewById(R.id.b1);
        backarrow = findViewById(R.id.backarrow);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Bajri_info.this,Bajri_prevention.class);
                startActivity(intent);

            }
        });
        backarrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Bajri_info.this,cropsmainpage.class);
                startActivity(intent);
            }
        });
    }
}