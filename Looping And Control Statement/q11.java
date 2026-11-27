

//Question 11: Write a java program to calculate the sum of digits in a number.

import java.util.Scanner;

public class q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int no = sc.nextInt();
        int sum = 0;

        while (no != 0) {
            int rem = no % 10;
            no = no / 10;
            sum = sum + rem;
        }

        System.out.println("Sum of digits: " + sum);
    }
}