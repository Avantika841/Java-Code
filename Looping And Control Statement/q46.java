/*Question 46: Write a Java program to display all Twin Primes between 1 and n.
Twin Primes are pairs of prime numbers that differ by 2.

Example: (3, 5), (5, 7), (11, 13).

Explanation:
Use loops:
? First, loop through numbers from 2 to n.
? For each, check if it and the next number +2 are both prime using an inner loop.
? If both are prime, print the pair.

Input:

n = 20

Output:

(3,5) (5,7) (11,13) (17,19)

Explanation:

Twin primes are prime numbers that differ by 2.*/

import java.util.Scanner;

public class q46
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter the upper limit :");
		int num = sc.nextInt();
		
		
		 
		 
		for(int i = 2 ; i<= num ; i++)
		{     
	        int factorcount=0;
		    int factorcount2 = 0;
			for(int j = 1 ; j <= i ; j++) //2 3 5 7 11 13 17 19 
			{   
		       
				if (i % j == 0 ) 
				{
					factorcount++; 
				}
				
			}
		
			
			
			int next = i+2;
			
		    for(int k = 1; k <=next ;k++) //9  11
			{
				if(next% k ==0)
				{
					factorcount2++;
				}
			}
			
	
			if(factorcount==2 && factorcount2==2)
			{
				System.out.println("("+i +" ," +next+")");
			}
	    }
			
	
		   sc.close();
	}
}