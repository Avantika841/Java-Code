/*Question 29: Rearrange the array so that even and odd numbers alternate. Assume the number of even 
and odd elements is equal.
Input:
Array = [1, 2, 3, 4, 5, 6]

Output:
Array = [2, 1, 4, 3, 6, 5]

Explanation:
Place an even number first followed by an odd number repeatedly until all elements are arranged alternately.*/

import java.util.Scanner;

public class q29
{
	public static void main(String args[])
	{
		Scanner sc  = new Scanner(System.in);
		
		int s = sc.nextInt();
		
		 int a[] = new int[s];
		 
		System.out.println("Enter equal no of even and odd Element in array : ");
		for(int i = 0 ; i< a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int even[] = new int[a.length/2];
		int odd[] = new int[a.length/2];
		
		int e = 0;
		int o = 0;
		
		//storing even odd numbers seperately.
		for(int i = 0; i < a.length;i++)
		{
			if(a[i] % 2 == 0)
			{
				even[e] = a[i];
				e++;
			}
			else
			{
				odd[o] = a[i];
				o++;
			}
		}
		
		//arraging even odd alternatively.
		for(int i = 0 ; i < a.length/2 ; i++)
		{
			a[2 * i] = even[i];
			a[2 * i +1] = odd[i];
		}
		
		//printing final array.
		for(int i = 0 ; i < a.length; i++)
		{
			System.out.print(a[i] +"  ");
		}
	}
}