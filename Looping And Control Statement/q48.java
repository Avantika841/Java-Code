/*Question 48: Task: Take an integer n and an integer k. Rotate the number n by k places to the left without
 using arrays or strings.
Hint: Use modulus and division to split and rearrange digits.
Input:

n = 123456
k = 2

Output:

345612

Explanation:

The first 2 digits are moved to the end of the number.*/

import java.util.Scanner;

public class q48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");// 123456
        int n = sc.nextInt();
		
		

        System.out.print("Enter k: ");// 2
        int k = sc.nextInt();

        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        k = k % count;

        int divisor = 1;

        for (int i = 1; i <= count - k; i++) {
            divisor = divisor * 10;
        }

        int firstPart = n / divisor;
        int remaining = n % divisor;

        int multiplier = 1;

        for (int i = 1; i <= k; i++) {
            multiplier = multiplier * 10;
        }

        int result = remaining * multiplier + firstPart;

        System.out.println("Rotated number: " + result);
    }
}