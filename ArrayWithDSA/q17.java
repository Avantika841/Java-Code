//Question 17: Write a Java program to count the number of even and odd elements present in a given integer array.


import java.util.Scanner;

public class q17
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
		
		int evenCount=0;
		int oddCount = 0;
		for(int i =0 ; i < arr.length ; i++)
		{
		 if( arr[i] % 2 == 0 )
		 {
			evenCount++;
		 }
		 else
         {
		 oddCount++;
		 }
		}
		System.out.println("Even Count is : " +evenCount);
		System.out.println("Odd Count is : " +oddCount);
	}
}
		
		