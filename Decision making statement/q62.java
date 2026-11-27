

//Question 62: Write a menu-driven Java program using switch case to perform arithmetic operations.

//Menu:
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division


import java.util.Scanner;

public class q62 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Arithmetic Menu =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Addition = " + (num1 + num2));
                break;

            case 2:
                System.out.println("Subtraction = " + (num1 - num2));
                break;

            case 3:
                System.out.println("Multiplication = " + (num1 * num2));
                break;

            case 4:
                if (num2 != 0) {
                    System.out.println("Division = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Invalid choice.");
        }

    }
}