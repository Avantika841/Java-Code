//Question 23: Write a java program to Check Number Is Duck Number or Not.
//Example : A Duck number is a positive number which has zeroes present in it, For example 3210, 
//8050896, 70709 are all Duck numbers.
//Please note that a number with only leading 0s is not considered a Duck Number.
//For example, numbers like 035 or 0012 are not considered as Duck Numbers.

import java.util.Scanner;

public class q23 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int duck =0; 
     
        while ( num>0){
        
       if (num % 10 == 0)
       {
        duck ++;
       }
        num = num /10;
       }
       

      if ( duck >=1)
      {
         System.out.println("Duck Number");
      }
    else
     {
          System.out.println("Not Duck Number");
     }
 }
}