package com.pluralsight;

import java.util.Scanner;

public class pos {
    Boolean isLarge = Boolean.TRUE;
    double priceLarge = 8.95;

    public static void main(String[] args) {

/*
EXERCISE 1
Create a Java application named sandwich-shop. This will be a point of sales application
to calculate the cost of a sandwich.
Remember: When creating a new Java project, create a new git repository and commit
your changes often! Don’t forget to push to github.com. Always share your IntelliJ
project to GitHub
Step 1
Prompt the user for the size of the sandwich (1 or 2):
a. 1: Regular: base price $5.45
b. 2: Large: base price $8.95
Prompt the user for their age:
a. Student (17 years old or younger) – receive a 10% discount
b. Seniors (65 years old or older) – receive a 20% discount
Display the cost of the sandwich to the screen
 */
        Scanner scanner = new Scanner(System.in);

        //state prices
        System.out.println("1: Regular: $5.45");
        System.out.println("2: Large: $8.95");

        //ask size
        System.out.print("What size would you like your sandwich? 1 or 2: ");
        int a1 = scanner.nextInt();
        int b2 = scanner.nextInt();

        //size Regular or Large? assign to a Boolean
        int a1 = 1;
        int b2 = 2;

        //figuring out the price...
        int price;

        if (choice == 1)
            double price = 5.45;
    }


}}
