
//Question 19: Write a java program to find the sum of the first and last digit of a number.

import java.util.Scanner;

public class q19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int ld = n % 10 ;

        while ( n > 9 ){
          n = n / 10 ;
        }

        System.out.println("Sum of the first and last digit of a number:" +(ld + n));

    }
}