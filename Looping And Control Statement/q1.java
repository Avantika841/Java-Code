//Question 1: Write a java program to print all natural numbers from 1 to n. using while loop.

import java.util.Scanner;

public class q1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number:");
        int n = sc.nextInt();

         int i=1;

      while(i<=n)
     {
        System.out.println(i);
        i++;
    }
}
}