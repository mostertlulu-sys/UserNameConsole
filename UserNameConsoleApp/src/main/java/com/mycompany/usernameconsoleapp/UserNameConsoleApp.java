/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.usernameconsoleapp;

import java.util.Scanner; // This must be outside the class

public class UserNameConsoleApp { // This name must match your file name

    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        
        System.out.println("Enter your name:");

        String userName = myObj.nextLine(); 
        
        System.out.println("User input: " + userName); 
    }
}
