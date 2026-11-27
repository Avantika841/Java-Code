//Question 29: Write a java program to display 1 to nth Prime Number

import java.util.Scanner;

public class q29
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter Any number :");
		int num = sc.nextInt();
		
		int primecount = 0;
		
		for (int i = 2; primecount < num ; i++)
		{
		     int factorcount = 0;
			 
			for(int j = 1 ; j <= i ; j++ )
			{
			  if(i % j == 0)
			  {
               factorcount++;	
			  }			   
			}
			
			if(factorcount == 2)
			{
				System.out.println(i);
				primecount++;
			}
		}
		sc.close();
	}
}