/*Question 34: Write a java program to find the frequency of each digit in a given integer.

Input:

Number = 112233

Output:

1 occurs 2 times
2 occurs 2 times
3 occurs 2 times */

import java.util.Scanner;
public class q34
{
  public static void main(String args [])
{
   Scanner sc = new Scanner(System.in);	
   System.out.println("Enter Any Number :");
   
   int num = sc.nextInt();
   
   for( int d = 0 ; d <= 9 ; d++)
   {
	   int temp = num;
	   int count = 0;
	   
	   while(temp > 0)
	   {
		   int rem = temp % 10;
		   if(rem == d)
		   {
			   count++;
		   }
		   temp = temp /10;
	   }
	   if (count > 0)
	   {
		   System.out.println(d +"  =  " +count  + " times ");
	   }
   }
   
}
}