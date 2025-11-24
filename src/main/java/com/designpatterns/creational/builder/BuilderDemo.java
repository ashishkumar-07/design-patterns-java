package com.designpatterns.creational.builder;

import java.time.LocalDate;

/**
 * Demonstrates the usage of the Builder pattern with the User class.
 */
public class BuilderDemo {
    public static void main(String[] args) {
        // Create a basic user with only required fields
        User basicUser = new User.Builder("johndoe", "john.doe@example.com")
                .build();
        
        System.out.println("Basic User:");
        System.out.println(basicUser);
        System.out.println();

        // Create a user with all possible fields
        User fullUser = new User.Builder("janesmith", "jane.smith@example.com")
                .firstName("Jane")
                .lastName("Smith")
                .dateOfBirth(LocalDate.of(1990, 5, 15))
                .phoneNumber("+1-555-123-4567")
                .addRole("ADMIN")
                .addRole("DEVELOPER")
                .isActive(true)
                .address("123 Main St, Anytown, USA")
                .build();
        
        System.out.println("Full User:");
        System.out.println(fullUser);
        System.out.println();

        // Create a user with some optional fields
        User partialUser = new User.Builder("bobdylan", "bob.dylan@example.com")
                .firstName("Bob")
                .lastName("Dylan")
                .addRole("USER")
                .isActive(false)
                .build();
        
        System.out.println("Partial User:");
        System.out.println(partialUser);
        
        // Example of building a user with validation
        try {
            User invalidUser = new User.Builder("", "invalid-email")
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("\nError creating user: " + e.getMessage());
        }
    }
}
