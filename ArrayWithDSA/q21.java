/*Question 21: Given an integer array and a specific element, write a Java program 
to find the index position of that element in the array. If the element is not found, 
print -1.*/
import java.util.Scanner;
public class q21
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
		
		System.out.println("Enter element:");
		int p = sc.nextInt();
		
		  int index = -1;
		 for (int i =0;i<a.length;i++)
		 {
			 if(p==a[i])
			 {
				 index = i;
				 break;
			 }
		 }
		 System.out.println("Index position of element:" +index);
		 sc.close();
		 
	}
}