/*Question 25: Write a Java program to check whether a number is an Armstrong Number or not.
    • 153 (3 digits):
	• (1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153) */

import java.util.Scanner;

public class q25 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;

        while (num != 0) {

            int rem = num % 10;

            int cube = rem * rem * rem;

            sum = sum + cube;

            num = num / 10;
        }

        if (sum == temp)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }
}