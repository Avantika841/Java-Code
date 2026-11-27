
//Question 13: Write a java program to enter a number and print its reverse.

import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int no = sc.nextInt();
        int rev = 0;

        while (no != 0) {
            int rem = no % 10;
            rev = (rev * 10)+ rem;
            no = no /10;
           
        }

        System.out.println("Reverse is : " + rev);
    }
}
