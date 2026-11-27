//Question 7: Write a java program to display the reverse array.

   import java.util.Scanner;
public class q7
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
		   
		    System.out.println("Display Array Values : ");
		    for (int i =0 ; i < arr.length ; i++)
			{
		         System.out.println(arr[i]);
			}
			 
			 
			 for(int i = 0 ; i < arr.length ; i++)
			 {
				 int temp=arr[0];
			     int j = 0;
				
               for (  j =0 ; j < arr.length-i-1; j++ )
			   {
                arr[j] = arr[j+1];
			   }	                     /* 2  4  3  6
			                                4  3  6  2
											3  6  4  2
		         							6  3  4  2 */
                arr[j] = temp;	   
			 }
			 System.out.println("Display Reverse Array :");
			 for(int i = 0 ; i < arr.length ; i++)
			 {
				 System.out.println(arr[i]);
			 }
		}
}