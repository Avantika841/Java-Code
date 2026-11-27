

//Question 53: Create a Java program to simulate a simple calculator using a switch case. It should take two numbers and an operator (+, -, *, /, %)
// as input and perform the corresponding operation.


import java.util.Scanner;

public class q53 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

     
        switch (operator) 
           {

            case '+':
                System.out.println("Result = " + (num1 + num2));
                break;

            case '-':
                System.out.println("Result = " + (num1 - num2));
                break;

            case '*':
                System.out.println("Result = " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0) {
                    System.out.println("Result = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            case '%':
                System.out.println("Result = " + (num1 % num2));
                break;

            default:
                System.out.println("Invalid operator");
        }

    }
}