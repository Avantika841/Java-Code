//Question 12: Write a program in java to insert an element at desired position from an array.


import java.util.Scanner;

public class q12
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size : ");
		int s = sc.nextInt();
		
		int arr[]= new int[s];
		
		
		System.out.println("Enter array Element : ");
		for(int i=0 ; i< (arr.length-1); i++)
		{
			arr[i]= sc.nextInt();
		}
		
		System.out.println("Enter index and value :");
		int idx = sc.nextInt();
		int value = sc.nextInt();
		
		
		System.out.println("Array before insert a value : ");
		for(int i = 0; i<arr.length;i++)
		{
		    System.out.println(arr[i]);
		}
		
		
		
		for(int i = (arr.length-2) ; i>=idx ; i--)  //arr.length - 2 means they give index value not length value .
		{
			arr[i+1]= arr[i];
		}
		arr[idx] =  value;
		
		System.out.println("Array After Inserting Element : ");
		for(int i = 0 ; i<arr.length; i++)
		{
			System.out.println(arr[i]);
		}
	}
}