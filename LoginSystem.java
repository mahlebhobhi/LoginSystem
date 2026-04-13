/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginsystem;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class LoginSystem {

    static String savedUsername = "";
    static String savedPassword = "";
    static String savedPhone = "";

    public static boolean checkUserName(String username) {
        if (username.contains("_") && username.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean checkPasswordComplexity(String password) {

        boolean capital = false;
        boolean number = false;
        boolean special = false;

        if (password.length() < 8) {
            return false;
        }

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                capital = true;
            }

            if (Character.isDigit(c)) {
                number = true;
            }

            if (!Character.isLetterOrDigit(c)) {
                special = true;
            }
        }

        if (capital && number && special) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean checkCellPhoneNumber(String phone) {
        if (phone.startsWith("+27") && phone.length() == 12) {
            return true;
        } else {
            return false;
        }
    }

    public static String registerUser(String username, String password, String phone) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber(phone)) {
            return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        }

        savedUsername = username;
        savedPassword = password;
        savedPhone = phone;

        return "User successfully registered.";
    }

    public static boolean loginUser(String username, String password) {
        if (username.equals(savedUsername) && password.equals(savedPassword)) {
            return true;
        } else {
            return false;
        }
    }

    public static String returnLoginStatus(boolean status, String firstName, String lastName) {
        if (status == true) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Register ===");

        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        System.out.print("Phone (+27...): ");
        String ph = sc.nextLine();

        String result = registerUser(u, p, ph);
        System.out.println(result);

        if (result.equals("User successfully registered.")) {

            System.out.println("\n=== Login ===");

            System.out.print("Username: ");
            String lu = sc.nextLine();

            System.out.print("Password: ");
            String lp = sc.nextLine();

            boolean login = loginUser(lu, lp);

            System.out.print("First name: ");
            String fn = sc.nextLine();

            System.out.print("Last name: ");
            String ln = sc.nextLine();

            System.out.println(returnLoginStatus(login, fn, ln));
        }

        sc.close();
    }
}