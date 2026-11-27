/*Question 24: Write a program in java to rotate an array by N positions ?
Array = [0, 3, 6, 9, 12, 14, 18, 20, 22, 25, 27]
Position = 4

Output:
Rotated Array = [12, 14, 18, 20, 22, 25, 27, 0, 3, 6, 9]*/

import java.util.Scanner;

public class q24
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
		
		System.out.println("Enter index position : ");
		int idx = sc.nextInt();
		
		for(int i = idx ; i < a.length ; i++)
		{
			System.out.print(a[i] +"  ");
		}
		
		for(int i = 0 ; i < idx; i++)
		{
			System.out.print(a[i] +"  ");
		}
		
		
		
	}
}