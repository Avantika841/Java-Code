//Question 16: Write a Java program to calculate the average of all elements present in an integer array.

import java.util.Scanner;

public class q16
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size : ");
		int s = sc.nextInt();
		
		int arr[]= new int[s];
		
		System.out.println("Enter array Element : ");
		for(int i=0 ; i< (arr.length); i++)
		{
			arr[i]= sc.nextInt();
		}
		 int sum = 0;
		 
		for(int i =0 ; i < arr.length ; i++)
		{
			sum = arr[i] + sum;
		}
		int avg = sum / s;
		System.out.println("Average : " +avg);
	}
	
}