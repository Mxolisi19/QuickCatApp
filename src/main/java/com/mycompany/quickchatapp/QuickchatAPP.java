/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp;

import java.util.Scanner;
/**
 
 * @author Student
 */
public class QuickchatAPP {

   

/**
 *
 * @author Student10531988 MXOLISI 
 */
public class QuickChatApp {

    public static void main(String[] args) {
        {
        // Scanner object to allow user input
        Scanner input = new Scanner(System.in);

        // login object to allow input validation
        Login login = new Login();

        // Declare variables
        String firstName, lastName, Username, Password, cellPhonenum;

        // Prompt user to enter their details
        System.out.print("Enter your first name: ");
        firstName = input.nextLine();

        System.out.print("Enter your last name: ");
        lastName = input.nextLine();

        System.out.print("Enter a valid username: ");
        Username = input.nextLine();

        // Validate username
        if (login.checkUsername(Username)) {
            System.out.print("Username successfully captured");
        } else {
            System.out.print("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters long");
        }

        // Prompt user to enter password
        System.out.print("Enter your password: ");
        Password = input.nextLine();

        // Prompt user to enter cellphone number
        System.out.print("Enter your cellphone number: ");
        cellPhonenum = input.nextLine();

        // Validate cellphone number
        if (login.checkcellPhonenum(cellPhonenum)) {
            System.out.print("Cellphone number successfully added");
        } else {
            System.out.print("Cellphone not correctly formatted or does not contain international code");
        }

        // Display the registration status
        System.out.println(login.registerUser(firstName, lastName, Username, Password, cellPhonenum));

        // Declare temporary variables to allow user to login
        String loginuserName, loginPassword;

        System.out.println("*************LOGIN*************");

        System.out.println("Please enter your login username: ");
        loginuserName = input.nextLine();

        System.out.println("Please enter your login password: ");
        loginPassword = input.nextLine();
        
        System.out.println(login.returnLoginStatus(firstName, lastName, Username, Password, loginuserName, loginPassword));
    }
    
    }
}
}
