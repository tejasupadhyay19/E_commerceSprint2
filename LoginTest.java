
package com.login.MyMavenProject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    // Test Case 1: Valid Login
    @Test
    public void validLoginTest() {

        String username = "admin";
        String password = "admin123";

        boolean loginStatus = checkLogin(username, password);

        Assert.assertTrue(loginStatus, "Valid login should succeed");

        System.out.println("Valid Login Test Passed");
    }

    // Test Case 2: Invalid Username
    @Test
    public void invalidUsernameTest() {

        String username = "wronguser";
        String password = "admin123";

        boolean loginStatus = checkLogin(username, password);

        Assert.assertFalse(loginStatus, "Invalid username should fail");

        System.out.println("Invalid Username Test Passed");
    }

    // Test Case 3: Invalid Password
    @Test
    public void invalidPasswordTest() {

        String username = "admin";
        String password = "wrongpassword";

        boolean loginStatus = checkLogin(username, password);

        Assert.assertFalse(loginStatus, "Invalid password should fail");

        System.out.println("Invalid Password Test Passed");
    }

    // Sample login validation logic
    public boolean checkLogin(String username, String password) {

        return username.equals("admin") &&
               password.equals("admin123");
    }
}
