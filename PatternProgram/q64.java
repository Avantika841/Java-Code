/*Q64. Write a java program to print this pattern.

	E	E	E	E	E
	D	D	D	D
	C	C	C
	B	B
	A
*/

public class q64
{
	public static void main(String args[])
	{   
	     char ch = 'E';
		for(int i = 5 ; i >=1;i--)
		{
			for(int j = i ; j >=1 ; j--)
			{
				System.out.print(ch+"  ");
			}
			ch--;
			System.out.println();
		}
	}
}