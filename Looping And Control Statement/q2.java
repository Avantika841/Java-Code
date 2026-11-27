

//Question 2: Write a java program to print all natural numbers in reverse (from n to 1). using a while loop.

import java.util.Scanner;

    public class q2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int i =n;
        while(i>=1)
    {
    System.out.println(i);
      i--;
    }
}
}