/*Question 52: Write a Java program to display the following series:

Input:
n = 9

Output:
2 729 4 512 6 343 8 216 10 125 12 64 14 27 16 8 18 1

Explanation:
The series contains n pairs.

Each pair consists of:
- An increasing even number.
- A decreasing cube value*/

public class q52
{
	public static void main(String args[])
	{
		int i = 2;
		int j = 9;
		
	  while (j != 0)
	 {
		System.out.print( i +" "+(j*j*j)+" ");
		
		i+=2;
		j--;	
	 }	
	}
}