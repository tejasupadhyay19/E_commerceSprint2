
package com.login.MyMavenProject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest {

    // Test Case 1: Valid Registration
    @Test
    public void validRegistrationTest() {

        boolean result = registerUser(
            "John",
            "john@gmail.com",
            "john123"
        );

        Assert.assertTrue(result);

        System.out.println("Valid Registration Test Passed");
    }

    // Test Case 2: Empty Fields
    @Test
    public void emptyFieldsTest() {

        boolean result = registerUser(
            "",
            "",
            ""
        );

        Assert.assertFalse(result);

        System.out.println("Empty Fields Test Passed");
    }

    // Test Case 3: Duplicate Email
    @Test
    public void duplicateEmailTest() {

        boolean result = registerUser(
            "John",
            "existing@gmail.com",
            "john123"
        );

        Assert.assertFalse(result);

        System.out.println("Duplicate Email Test Passed");
    }

    // Sample registration validation
    public boolean registerUser(
        String name,
        String email,
        String password) {

        if (name.isEmpty() ||
            email.isEmpty() ||
            password.isEmpty()) {
            return false;
        }

        if (email.equals("existing@gmail.com")) {
            return false;
        }

        return true;
    }
}
