/*Question 54: Write a java program to display following series :
1 2 4 7 11 16 22 29 37 46.

Input:

n = 10

Output:

1 2 4 7 11 16 22 29 37 46

Description:

The difference between terms increases by 1:
+1, +2, +3, +4, +5, +6…*/

import java.util.Scanner;

public class q54
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Any Number :");
		
		int num = sc.nextInt();
		 int increase= 1;
		for (int j =0;j < num ;j++)//0 1 2 3...
		{
			 
			System.out.print(increase +"  "); //1 2 4 7 ...
			increase = increase +(j + 1);
		 
		}
	}
}