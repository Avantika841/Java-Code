
//Question 7: Write a java program to display the reverse array.

   import java.util.Scanner;
public class qc4
{
	public static void main(String args [])
		{
		Scanner sc = new Scanner(System.in);
		 
		System.out.println("Enter Size Of Array :");
		   int n = sc.nextInt();
		   
		   
		   int arr [] = new int [n];
		   
		   System.out.println("Enter Array Values:");
		   
		   for (int i = 0 ; i < arr.length ; i++)
		   {
			   arr [i] = sc.nextInt();
		   }
		    System.out.println("Before REverse Array Values : ");
		    for (int i =0 ; i < arr.length ; i++)
			{
		         System.out.println(arr[i]);
			}
			 
			 for(int i = n ; i > 0 ; i--)
			 {
				 System.out.println(a[i]);
			 }

			
		}
}