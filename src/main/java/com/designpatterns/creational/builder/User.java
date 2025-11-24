package com.designpatterns.creational.builder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * A User class that uses the Builder pattern for object creation.
 * Demonstrates how to create complex objects with many optional parameters.
 */
public class User {
    // Required parameters
    private final String username;
    private final String email;
    
    // Optional parameters - initialized to default values
    private final String firstName;
    private final String lastName;
    private final LocalDate dateOfBirth;
    private final String phoneNumber;
    private final List<String> roles;
    private final boolean isActive;
    private final String address;

    // Private constructor that takes a builder
    private User(Builder builder) {
        this.username = builder.username;
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.dateOfBirth = builder.dateOfBirth;
        this.phoneNumber = builder.phoneNumber;
        this.roles = builder.roles;
        this.isActive = builder.isActive;
        this.address = builder.address;
    }

    // Getters
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getPhoneNumber() { return phoneNumber; }
    public List<String> getRoles() { return new ArrayList<>(roles); } // Defensive copy
    public boolean isActive() { return isActive; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", roles=" + roles +
                ", isActive=" + isActive +
                ", address='" + address + '\'' +
                '}';
    }

    /**
     * The Builder class for User
     */
    public static class Builder {
        // Required parameters
        private final String username;
        private final String email;
        
        // Optional parameters - initialized to default values
        private String firstName = "";
        private String lastName = "";
        private LocalDate dateOfBirth = null;
        private String phoneNumber = "";
        private List<String> roles = new ArrayList<>();
        private boolean isActive = true;
        private String address = "";

        /**
         * Constructor with required parameters
         */
        public Builder(String username, String email) {
            if (username == null || username.trim().isEmpty()) {
                throw new IllegalArgumentException("Username cannot be null or empty");
            }
            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Valid email is required");
            }
            this.username = username;
            this.email = email;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder dateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder addRole(String role) {
            if (role != null && !role.trim().isEmpty()) {
                this.roles.add(role);
            }
            return this;
        }

        public Builder isActive(boolean isActive) {
            this.isActive = isActive;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        /**
         * Build the User object
         */
        public User build() {
            return new User(this);
        }
    }
}
