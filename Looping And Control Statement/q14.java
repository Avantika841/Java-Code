

//Question 14: Write a java program to check whether a number is palindrome or not.

import java.util.Scanner;

public class q14{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();
       int rem ;
       int rev = 0;
       int temp= n ;

       while( n != 0){
          rem = n % 10;
          rev = rev * 10 + rem ;
          n = n /10 ;
       }
      if ( rev ==temp)
          System.out.println("Palindrome ");
     else
          System.out.println("Not Palindrome ");
    }
}
