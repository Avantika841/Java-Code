/*Q69. Write a java program to print this pattern.

	1
	A	B
	1	2	3
	A	B	C	D
	1	2	3	4	5
*/
public class q69
{
	public static void main(String args[])
	{
		for(int i = 1 ; i <= 5 ; i++)
		{
			char ch = 'A';
			int num = 1;
			for(int j = 1; j <= i ; j++)
			{
				if( i % 2 == 0)
				{
					System.out.print(ch+" ");
					ch++;
				}
				else
				{
					System.out.print(num+" ");
					num++;
				}
			}
			System.out.println();
		}
	}
}