    // Write a Java program to find the minimum among three numbers.

import java.util.Scanner;

public class q47 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int a = sc.nextInt();

        System.out.println("Enter second number : ");
        int b = sc.nextInt();

        System.out.println("Enter third number : ");
        int c = sc.nextInt();

        int min = (a < b && a < c)  ? a  : (b < c ? b : c);

        System.out.println("Minimum number is : " + min);
    }
}