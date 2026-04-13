/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchatapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class LoginTest {
    
    public LoginTest() {
    }
    /**
     * Test of checkUsername method, of class Login.
     */
    @Test
    public void testCheckUsername() {
        System.out.println("checkUsername");
        String username = "Mxo_";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkUsername(username);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of registrationUser method, of class Login.
     */
    @Test
    public void testRegistrationUser() {
        System.out.println("registrationUser");
        String name = "Mxolisi";
        String surname = "Botile";
        String username = "Mxo_";
        String password = "MxoBotile#07";
        String cellPhonenum = "0761378689";
        Login instance = new Login();
        String expResult = "Login successfull";
        String result = instance.registrationUser(name, surname, username, password, cellPhonenum);
        assertEquals(expResult, result);

    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "Mxo_";
        String password = "MxoBotile#77";
        String loginUsername = "Mxo_";
        String loginPassword = "MxoBotile#77";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.loginUser(username, password, loginUsername, loginPassword);
        assertEquals(expResult, result);

    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "MxoBotile#77";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
      
    }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        String name = "Mxolisi";
        String surname = "Botile";
        String username = "Mxo_";
        String password = "MxoBotile#07";
        String loginUsername = "Mxo_";
        String loginPassword = "MxoBotile#07";
        Login instance = new Login();
        String expResult = "";
        String result = instance.returnLoginStatus(name, surname, username, password, loginUsername, loginPassword);
        assertEquals(expResult, result);
      
    }

    /**
     * Test of checkcellPhonenum method, of class Login.
     */
    @Test
    public void testCheckcellPhonenum() {
        System.out.println("checkcellPhonenum");
        String cellPhonenum = "+27761378689";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkcellPhonenum(cellPhonenum);
        assertEquals(expResult, result);
   
    }

    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String firstName = "Mxolisi";
        String lastName = "Botile";
        String Username = "Mxo_";
        String Password = "MxoBotile#07";
        String cellPhonenum = "0761378689";
        Login instance = new Login();
        String expResult = "";
        String result = instance.registerUser(firstName, lastName, Username, Password, cellPhonenum);
        assertEquals(expResult, result);

    }
    
}
