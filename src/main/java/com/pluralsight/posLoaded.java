package com.pluralsight;
import java.util.Scanner;

public class posLoaded {
    public static void main(String[] args) {
/*
Prompt the user for the size of the sandwich (1 or 2):
a. 1: Regular: base price $5.45
b. 2: Large: base price $8.95
Prompt the user if they would like the sandwich "loaded" (yes/no). If so there is an
additional cost for a loaded sandwich
a. Regular: $1.00
b. Large: $1.75
Prompt the user for their age:
a. Student (17 years old or younger) – receive a 10% discount
b. Seniors (65 years old or older) – receive a 20% discount
Display the cost of the sandwich to the screen
 */
        Scanner scanner = new Scanner(System.in);

        //restate prices
        System.out.println("1: Regular: $5.45");
        System.out.println("2: Large: $8.95");

        System.out.print("Would you like 1 or 2?: ");
        int size = scanner.nextInt();

        double sandwichPrice;
        //applying size to boolean for variable sandwichPrice
        if (size == 1) {
            sandwichPrice = 5.45;
        } else if (size == 2) {
            sandwichPrice = 8.95;
        } else {
            System.out.print("Please pick either Regular or Large. Defaulting to Regular size.");
            sandwichPrice = 5.45;
        }

            //Loaded question and prices
            System.out.println("1: Regular: $1.00");
            System.out.println("2: Large: $1.75");
            System.out.print("Would you like it loaded?: (yes/no) ");
        String loadedY = scanner.next();
        boolean loaded = loadedY.equalsIgnoreCase("yes");

        double loadedPrice = 0;

            //applying size to boolean for variable sandwichPrice
        if (loaded) {
            if (size == 1) {
                loadedPrice = 1.00;
            } else if (size == 2) {
                loadedPrice = 1.75;
                System.out.println("You want it loaded!");
            } else {
                System.out.println("Not loaded.");
            }
            // ask age
            System.out.println("What is your age?: ");
            int age = scanner.nextInt();
            //discount variable to apply to if and else statement
            double discount = 0;
            //assign age to if/else  to apply discount
            if (age <= 17) {
                discount = 0.10;
                System.out.println("You get a student discount!");
            } else if (age >= 65) {
                discount = 0.20;
                System.out.println("You get a senior discount!");
        }
            //final prices
            double loadedTotal = sandwichPrice + loadedPrice;
            double grandTotal = loadedTotal * (1 - discount);

            System.out.println("Your total is: $" + grandTotal);
        }
    }
}
