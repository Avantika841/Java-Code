
//Question 9: Write a java program to print a multiplication table of any number.

import java.util.Scanner;

public class q9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();
        
        int i =1;
        while ( i <=10){
        
         int t = n * i ;

        System.out.println( n + " *"   + i  + " ==>" +t);
          i++;
   }

   }
}