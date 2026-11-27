//Write a Java program to check whether the absolute difference between two numbers is greater than 10.

import java.util.Scanner;

public class q50 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int a = sc.nextInt();

        System.out.println("Enter second number: ");
        int b = sc.nextInt();

       // int difference = a-b;
        int difference = Math.abs(a - b);

        String result = difference > 10  ? "Absolute difference is greater than 10" : "Absolute difference is not greater than 10";
        System.out.println(result);
    }
}