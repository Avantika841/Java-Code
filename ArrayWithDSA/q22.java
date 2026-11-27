/*Question 22: Write a Java program to check whether two integer arrays are equal.
Two arrays are considered equal*/

import java.util.Scanner;

public class q22
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		int r = sc.nextInt();
		
		int a[] = new int [s];
		int b[] = new int [r];
		
		System.out.println("Enter 1st Array Element : ")
		for(int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter 2nd Array Element : ")
		for(int i = 0 ; i < b.length ; i++)
		{
			b[i] = sc.nextInt();
		}
		
		if(a.length == b.length)
		{
			boolean found = false;
			
		  for(int i = 0 ; i < a.length ;i++)
		   {
		   
			   if(a[i] != b[i])
			   {
				   found = true;
				   break;
			   }
		   
		   }
		  if(found == true)
		   {
			System.out.println(" Not Equal");
		   }
		  else
		  {
			System.out.println(" Equal");
		  }
	   }
	   else
	    {
		  System.out.println("Not equal length");
	    }
   }
}