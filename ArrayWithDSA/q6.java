//Question 6: Write a java program to search an element in an array , its element found or not.

 import java.util.Scanner;
 public class q6
 {
	 public static void main (String args [])
	 {
		Scanner sc =new Scanner(System.in);
		 
		System.out.println("Enter Size Of Array :");
		   int n = sc.nextInt();
		   
		   
		   int arr [] = new int [n];
		   
		   System.out.println("Enter Array Values:");
		   
		   for (int i = 0 ; i < arr.length ; i++)
		   {
			   arr [i] = sc.nextInt();
		   }
		   
		   System.out.println("Enter Element you want to Search in Array:");
		    int e = sc.nextInt();
			
			boolean flag = false ;
			
			for (int i =0 ;i < arr.length ; i++)
			{
				
				if(e == arr[i])
                {
                   flag = true;
				   break;
                }
			}
                if (flag ==true)
                {
                System.out.println("Element is found");
                }
				else
				{
                System.out.println("Element is not found");
                }	
            
	 }
 }	 
		   
			
		  
		 