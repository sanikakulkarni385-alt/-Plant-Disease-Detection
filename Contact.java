package com.example.mainpage2;

public class Contact {

    private String name, email, message;

    public Contact() {
        // Default constructor required for calls to DataSnapshot.getValue()
    }

    public Contact(String name, String email, String message) {
        this.name = name;
        this.email = email;
        this.message = message;
    }

    public String getName(){ return name; }
    public String getEmail() {
        return email;
    }

    public String getMessage() {
        return message;
    }
}
