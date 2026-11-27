// Write a Java program to find the maximum among three numbers.

import java.util.Scanner;

public class q41 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int a = sc.nextInt();

        System.out.println("Enter second number : ");
        int b = sc.nextInt();

        System.out.println("Enter third number : ");
        int c = sc.nextInt();

        int max = (a > b && a > c)   ? a   : (b > c ? b : c);

        System.out.println("Maximum number is : " + max);
    }
}