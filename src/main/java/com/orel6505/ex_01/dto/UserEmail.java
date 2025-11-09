package com.orel6505.ex_01.dto;

// This is just a plain Java object, not an entity
public class UserEmail {
    private String firstName;
    private String email;

    // The constructor MUST match the fields in the JPQL query
    public UserEmail(String firstName, String email) {
        this.firstName = firstName;
        this.email = email;
    }

    // --- Getters and Setters ---

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}