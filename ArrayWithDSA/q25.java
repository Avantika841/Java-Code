/*Question 25: Move all zeros in an array to the end while maintaining the relative order of non-zero elements.

Array = [0, 1, 0, 3, 12]

Output:
Array = [1, 3, 12, 0, 0] */

import java.util.Scanner;

public class q25
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array : ");
		int size = sc.nextInt();
		
		int a[] = new int[size];
		
		System.out.println("enter array element : ");
		for(int i = 0 ; i < a.length ; i++)
		{
			 a[i]= sc.nextInt();
		}
		
		   int k = 0;
		for(int i = 0 ; i < a.length; i++)
		{
		    if(a[i] != 0)      //[0, 1, 0, 3, 12]
			{
				a[k] = a[i];    //a = [1, 3, 12, 3, 12]
                 k++;             //k = 3
				
			}                   
		}
		while( k < a.length)
		{
			 a[k] = 0;
			 k++;
		}
		
		/*Now let's execute the while loop. 
		
             Iteration	Condition	  Operation	      Array
                   1	3 < 5 (True)	a[3] = 0	1 3 12 0 12
                   2	4 < 5 (True)	a[4] = 0	1 3 12 0 0
                   3	5 < 5 (False)	Stop	    1 3 12 0 0   */
		
		System.out.println("Modified Array");
		for(int i = 0 ; i < a.length ; i++)
		{
			System.out.print(a[i] +"  ");
		}
		
	}
}