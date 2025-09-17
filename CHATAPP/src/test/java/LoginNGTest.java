/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */

import org.testng.Assert;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class LoginNGTest {
    
    @Test
    public void testValidRegistration() {
        Login user = new Login("u_1", "Password@1", "+27123456789");
        String result = user.registerUser();
        Assert.assertEquals(result, "User registered successfully.");
    }

    @Test
    public void testInvalidUsername() {
        Login user = new Login("user1", "Password@1", "+27123456789");
        String result = user.registerUser();
        Assert.assertTrue(result.contains("Username is not correctly formatted"));
    }

    @Test
    public void testInvalidPassword() {
        Login user = new Login("u_1", "pass", "+27123456789");
        String result = user.registerUser();
        Assert.assertTrue(result.contains("Password is not correctly formatted"));
    }

    @Test
    public void testInvalidPhoneNumber() {
        Login user = new Login("u_1", "Password@1", "0123456789");
        String result = user.registerUser();
        Assert.assertTrue(result.contains("Cellphone number is incorrectly formatted"));
    }

    @Test
    public void testSuccessfulLogin() {
        Login user = new Login("u_1", "Password@1", "+27123456789");
        user.registerUser();
        boolean loggedIn = user.loginUser("u_1", "Password@1");
        Assert.assertTrue(loggedIn);
    }

    @Test
    public void testFailedLogin() {
        Login user = new Login("u_1", "Password@1", "+27123456789");
        user.registerUser();
        boolean loggedIn = user.loginUser("u_1", "WrongPass");
        Assert.assertFalse(loggedIn);
    }
}
