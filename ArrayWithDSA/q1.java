//Question 1: Write a Java program to input an array & display it.


   import java.util.Scanner;
   
   public class q1
   {
	   public static void main(String args [])
	   {
		    Scanner sc = new Scanner(System.in);
			
			int a[] = new int[5];
			
			System.out.println("Enter five values in array : ");
			for (int i = 0 ; i < a.length ; i++ )
			{
				a[i] = sc.nextInt();
			}
			System.out.println("Display array Values : ");
			for (int i =0 ; i < a.length ; i++ )
			{
				System.out.println(a[i]);
			}
	   }
   }