package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name");
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Middle Name: ");
        String middleName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Suffix: ");
        String suffix = scanner.nextLine();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("first name or last name can't be empty");
            return;
        }

        String fullName = firstName;
        if (!middleName.isEmpty()) {
            fullName += " " + middleName.charAt(0) + ". ";
        }
        fullName += " " + lastName;
        if (!suffix.isEmpty()) {
            fullName += ", " + suffix;
        }

        System.out.println("\nFull name: " + fullName);
    }
}
