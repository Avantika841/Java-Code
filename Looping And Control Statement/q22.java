

//Question 22: Write a java program to Check Number Is Perfect Number or Not.
//Example : perfect number, a positive integer that is equal to the sum of its proper divisors. 
//The smallest perfect number is 6,which is the sum of 1, 2, and 3. Other perfect numbers are 28, 496, 
//and 8,128.

import java.util.Scanner;

public class q22 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();
       int result=0;
        int i=1;

       while(i<n){
       
       if (n%i==0)
      {
        result = result + i;
         
      }
      i++;
}
     if (result == n)
       {
        System.out.println("Perfect Number");
        }
     else
      {
         System.out.println(" Not Perfect Number");
      }

    }
}
