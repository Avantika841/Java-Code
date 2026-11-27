/*Question 32: Write a java program to display 1 to nth Strong Number.
1 and 2 are Strong Numbers because 1! = 1 and 2! = 2.
145 is also a Strong Number because 1! + 4! + 5! = 145.*/

import java.util.Scanner;

public class q32
{
  public static void main(String args [])
{
   Scanner sc = new Scanner(System.in);	
   System.out.println("Enter Number upto that you print strong number :");
   
   int r = sc.nextInt();
   
   for( int  i = 1 ; i <= r ; i++)
   {
	   int temp = i;
	   int sum = 0;
	   
	   while(temp >0)
	   {
		   int rem = temp % 10;
		   
		   int fact = 1;
		   
		   for(int j = 1 ; j <= rem ; j++)
		   {
			   fact = fact * j;
		   }
		   
		   sum = sum + fact;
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