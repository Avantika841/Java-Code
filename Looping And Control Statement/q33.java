/*Question 33: Write a java program to display 1 to nth Armstrong Number

0 and 1 are Armstrong Numbers.
153 and 370 are Armstrong Numbers because the sum of cubes of their digits equals the num */

import java.util.Scanner;

public class q33
{
  public static void main(String args [])
{
   Scanner sc = new Scanner(System.in);	
   System.out.println("Enter Number upto which you want to print Armstrong number :");
   
   int r = sc.nextInt();
   
   for(int i = 1 ; i <= r ; i++)
   {
	 int temp = i;
	 int sum = 0;
     
     while(temp > 0)
	 {
		 int rem = temp % 10;
		 int cube = rem * rem * rem;
		 
		 sum = sum + cube;
		 temp = temp / 10;
	 }	
     
      if(sum == i)
	  {
		  System.out.println(i);
	  }		  
   }
      sc.close();
}
}

