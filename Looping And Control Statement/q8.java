//Question 8: Write a java program to find the sum of all odd numbers between 1 to n.

import java.util.Scanner;

public class q8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

       int i =1;
       int sum = 0 ;
     while ( i <= n){
      if ( i % 2 != 0 )
     {
      sum = sum +i ;
     }
    i++;
      }
        System.out.println("Sum of all odd numbers : "  +sum);
    

    }
}