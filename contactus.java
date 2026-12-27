package com.example.mainpage2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class contactus extends AppCompatActivity {

    private EditText nameInput, emailInput, messageInput;
    private Button submitButton;
    private DatabaseReference databaseReference;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactus);

        // Initialize Firebase Database
        databaseReference = FirebaseDatabase.getInstance().getReference("contacts");

        // Initialize Views
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        messageInput = findViewById(R.id.messageInput);
        submitButton = findViewById(R.id.submitButton);

        // Handle Submit Button Click
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveContact();
            }
        });
    }

    private void saveContact() {
        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String message = messageInput.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(message)) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        // Generate unique ID
        String id = databaseReference.push().getKey();

        // Create Contact object
        Contact contact = new Contact(name, email, message);

        // Store in Firebase
        if (id != null) {
            Log.d("ContactUs", "Name: " + name + ", Email: " + email + ", Message: " + message + ", ID: " + id); // Log values

            databaseReference.child(id).setValue(contact)
                    .addOnSuccessListener(aVoid -> {
                        Log.d("ContactUs", "Message Sent successfully"); // Log success
                        Toast.makeText(contactus.this, "Message Sent", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> {
                        Log.e("ContactUs", "Failed to send message", e); // Log failure
                        Toast.makeText(contactus.this, "Failed to send message", Toast.LENGTH_SHORT).show();
                    });
        }
    }
}