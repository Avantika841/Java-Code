/*Question 20: Write a Java program to print all elements from an integer 
array that are greater than a given number.*/


import java.util.Scanner;
public class q20
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size of an array");
		
		int s = sc.nextInt();
		
		  int a[] = new int [s]; 
		System.out.println("Enter Array Element:");
		for(int i = 0 ;i < a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("Before Updation Array Element:");
		for(int i = 0 ;i < a.length; i++)
		{
			System.out.println(a[i]);
		}
		System.out.println("Enter Element :");
		int num = sc.nextInt();
		
		System.out.println("After Updation:");
		for (int i = 0 ; i<a.length;i++)
		{
			if(a[i] > num)
			{
				System.out.println(a[i]);
			}
		}
	}
}
	   
			
	
