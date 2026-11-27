//Question 8: Write a java program to find missing elements in an array.
 import java.util.Scanner;
public class q8
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("Enter Size Of Array :");
		   int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		System.out.println("Enter Array Element : ");
		for(int i =0 ; i<arr.length;i++)
		{
			 arr[i] = sc.nextInt();
		}
		
		int max = arr[0];
		
		//here we get maximum number
		for(int i =1 ; i<arr.length; i++)
		{
			if (arr[i] > max)
			{
				max = arr[i];
			}
		}
		System.out.println("maximum : " +max);
		
		
		//here we get minimum number.
		int min = arr[0];
		for(int i =1 ; i<arr.length; i++)
		{
			if (arr[i] < min)
			{
				min = arr[i];
			}
		}
		System.out.println("minimum : " +min);
		
		
		
		System.out.println("Missing Elements are :");
		
		for(int start = min ; start <= max ; start++)
		 {
			boolean found = false ;
			
			for (int i = 0 ; i < arr.length ; i++ )
			{
			  if ( start == arr[i])
			  {
				found = true;
				break;
			  }
			  
		    }
			  if (found == false)
			  {
				System.out.println(start+" ");
			  }
		}
	}
}
			
		