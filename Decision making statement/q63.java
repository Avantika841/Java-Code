

//Question 63: Write a menu-driven Java program using switch case.

//Menu:
//1. Check whether a number is positive, negative, or zero.
//2. Check whether a number is even or odd.
//3. Find the maximum number between two numbers.

import java.util.Scanner;

public class q63 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Menu =====");
        System.out.println("1. Check Positive, Negative or Zero");
        System.out.println("2. Check Even or Odd");
        System.out.println("3. Find Maximum Between Two Numbers");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter a number: ");
                int num = sc.nextInt();

                if (num > 0) {
                    System.out.println("Number is Positive");
                } else if (num < 0) {
                    System.out.println("Number is Negative");
                } else {
                    System.out.println("Number is Zero");
                }
                break;

            case 2:
                System.out.print("Enter a number: ");
                int n = sc.nextInt();

                if (n % 2 == 0) {
                    System.out.println("Number is Even");
                } else {
                    System.out.println("Number is Odd");
                }
                break;

            case 3:
                System.out.print("Enter first number: ");
                int num1 = sc.nextInt();

                System.out.print("Enter second number: ");
                int num2 = sc.nextInt();

                if (num1 > num2) {
                    System.out.println("Maximum number = " + num1);
                } else if (num2 > num1) {
                    System.out.println("Maximum number = " + num2);
                } else {
                    System.out.println("Both numbers are equal.");
                }
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }
}