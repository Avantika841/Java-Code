

//Question 12: Write a java program to calculate the product of digits in a number.

import java.util.Scanner;

public class q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int no = sc.nextInt();
        int multi = 1;

        while (no != 0) {
            int rem = no % 10;
            no = no / 10;
            multi = multi * rem;
        }

        System.out.println("Multiplication of digits: " + multi);
    }
}