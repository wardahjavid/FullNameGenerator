package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner myscanner = new Scanner(System.in);
        System.out.println("Please enter your name.");
        System.out.println("First Name: ");
        String firstName = myscanner.nextLine();
        System.out.println("Middle Name: ");
        String middleName = myscanner.nextLine();
        System.out.println("Last Name: ");
        String lastName = myscanner.nextLine();
        myscanner.close();


        if (firstName.endsWith("ah") && lastName.startsWith("Wa")) {
            System.out.println("This is true!");
        } else {
            System.out.println("This is false");
        }

        String fullName = "Wardah Javid";
        firstName = fullName.substring(0, 6);
        System.out.println(firstName);
        lastName = fullName.substring(7);
        System.out.println(lastName);



    }
}
