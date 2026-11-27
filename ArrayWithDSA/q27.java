/*Question 27: Write a java program to count the frequency of each element in a given array.


Array = [1, 2, 2, 3, 3, 3, 4]  
Output:
1 ? 1 time
2 ? 2 times
3 ? 3 times
4 ? 1 times  */

import java.util.*;

public class q27
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array : ");
		int size = sc.nextInt();
		
		int a[] = new int[size];
		
		 System.out.println("Enter element of array : ");
		 for(int i = 0 ; i < a.length ; i++)
		 {
			 a[i] = sc.nextInt();
		 }
		 
		 Arrays.sort(a);
			  int count = 1;
			 for(int j = 0 ; j < a.length-1  ; j++)
			 {
				 if(a[j] == a[j+1])
				 {
					 count ++;
				 }
				 else
				 {
					 System.out.println(a[j] +" " +count +"  times " );
					 count =1;
				 }
			 }
			 System.out.println(a[a.length-1]+"  " +count +" times");
		 
		 
	}
}

