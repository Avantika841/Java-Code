/*Question 26: Write a java program to Check Number Is Neon Number or Not.
Example : A neon number is a number where the sum of digits of the square of the number is equal to the number.

Examples

• 9:
	• Square: 9² = 81
	• Sum of digits of 81: (8 + 1 = 9) */

import java.util.Scanner;

public class q26 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int square = num * num;
        int sum = 0;
        int temp = square;

        while (temp > 0) {
            int digit = temp % 10;
			
            sum = sum + digit;
			
            temp = temp / 10;
        }

        if (sum == num) {
            System.out.println(num + " is a Neon Number");
        } else {
            System.out.println(num + " is not a Neon Number");
        }
    }
}