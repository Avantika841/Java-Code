/*Question 19: Given an integer array, replace all the negative numbers in the array
 with 0 and print the updated array.*/
 
 import java.util.Scanner;
 public class q19
 {
	 public static void main(String args [])
	 {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Size of array:");
		 
		 int s = sc.nextInt();
		 
		 int a[] = new int [s]; 
		 System.out.println("Enter Positive Negative array element :");
		  for(int i = 0; i<a.length;i++)
		  {
			  a[i] = sc.nextInt();
		  }
		  System.out.println("Before Updation :");
		  for(int i=0;i<a.length;i++)
		  {
			  System.out.println(a[i]);
		  }
		  System.out.println("After Replacing Negative value with 0:");
		  
		  for( int i =0 ; i <a.length; i++)
		  {
			  if(a[i] < 0)
			  {
				  a[i]=0;
			  }
		  }
		  
		  for(int i = 0 ; i < a.length ; i++)
		  {
		  
		  System.out.println(a[i]);
		  
		  }
	 }
 }
		  
		  
		 