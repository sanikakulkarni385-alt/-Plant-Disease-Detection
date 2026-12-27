package com.example.mainpage2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class chatbot extends AppCompatActivity {

    private EditText userInput;
    private TextView chatOutput;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        userInput = findViewById(R.id.userInput);
        chatOutput = findViewById(R.id.chatOutput);
        Button sendButton = findViewById(R.id.sendButton);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = userInput.getText().toString().trim().toLowerCase(); // Normalize input
                String response = getResponse(input);
                chatOutput.setText(response);
            }
        });
    }

    private String getResponse(String input) {
        if (input.contains("hello")) {
            return "How can I help you?";
        }
        if (input.contains("yellow spots") || input.contains("plant leaves have yellow spots")) {
            return "Yellow spots could indicate fungal or bacterial infections. Please upload an image for accurate diagnosis and recommended treatments.";
        }
        if (input.contains("fungal infection") || input.contains("treatment for fungal")) {
            return "Fungal infections can be treated with fungicides, neem oil, or organic solutions like baking soda spray.";
        }
        if (input.contains("home remedies") || input.contains("can i use home remedies")) {
            return "Yes, some natural treatments like neem oil, garlic spray, and baking soda mixtures can help.";
        }
        if (input.contains("what is this app")) {
            return "This app helps you detect plant diseases by analyzing images of affected leaves. Simply upload a picture, and our AI will diagnose the disease.";
        }
        if (input.contains("how do i use this app")) {
            return "Take a clear picture of the affected plant part and upload it. The app will analyze the image and provide a diagnosis.";
        }
        if (input.contains("potato disease")) {
            return "Potato diseases can include blight or bacterial wilt. Please upload an image for accurate diagnosis.";
        }
        if (input.contains("tomato disease")) {
            return "Tomato diseases like early blight or powdery mildew can be treated with fungicides or organic sprays.";
        }
        if (input.contains("prevent plant diseases")) {
            return "Regular plant care, proper spacing, crop rotation, and using disease-resistant varieties can help prevent infections.";
        }

        return "I'm not sure about that. Please ask something else!";
    }
}
