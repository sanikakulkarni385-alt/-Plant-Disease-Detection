package com.example.mainpage2;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import android.content.Intent;
import android.widget.Button;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    FloatingActionButton floatingActionButton;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView home = findViewById(R.id.home);
        ImageView plantlib = findViewById(R.id.pantli);
        ImageView contact = findViewById(R.id.contact);
        ImageView help = findViewById(R.id.help);
        ImageView about = findViewById(R.id.about);
        ImageView account = findViewById(R.id.accout);
        Button click = findViewById(R.id.scanplant);
        floatingActionButton= findViewById(R.id.floating);
        click.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // The 'if' condition was redundant here.
                Intent intent = new Intent(MainActivity.this, Scanner.class);
                startActivity(intent);
            }
        });


        ArrayList<SlideModel> imageList = new ArrayList<>(); // Create image list


        imageList.add(new SlideModel(R.drawable.images1, null));
        imageList.add(new SlideModel(R.drawable.images2, null));
        imageList.add(new SlideModel(R.drawable.images3, null));
        ImageSlider imageSlider = findViewById(R.id.image_slider);
        imageSlider.setImageList(imageList);

        ArrayList<SlideModel> imageList1 = new ArrayList<>(); // Create image list


        imageList1.add(new SlideModel(R.drawable.tip1, null));
        imageList1.add(new SlideModel(R.drawable.tip2, null));
        imageList1.add(new SlideModel(R.drawable.tip3, null));
        imageList1.add(new SlideModel(R.drawable.tip4, null));
        ImageSlider imageSlider1 = findViewById(R.id.image_slider1);
        imageSlider1.setImageList(imageList1);


        plantlib.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, plantlibrary.class);
                startActivity(intent);
                Toast.makeText(MainActivity.this, "plantlibrary", Toast.LENGTH_SHORT).show();

            }
        });
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, contactus.class);
                startActivity(intent);
                Toast.makeText(MainActivity.this, "contactus", Toast.LENGTH_SHORT).show();

            }
        });
        help.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, Help.class);
                startActivity(intent);
                Toast.makeText(MainActivity.this, "Help", Toast.LENGTH_SHORT).show();

            }
        });
        about.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, aboutus.class);
                startActivity(intent);
                Toast.makeText(MainActivity.this, "About Us", Toast.LENGTH_SHORT).show();
            }
        });


        account.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, UserProfile.class);
                startActivity(intent);
                Toast.makeText(MainActivity.this, "Account", Toast.LENGTH_SHORT).show();

            }
        });

        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, chatbot.class);
                startActivity(intent);

                Toast.makeText(MainActivity.this, "chatbot", Toast.LENGTH_SHORT).show();

            }
        });

    }

    public void Logout(View view) {

    }
}