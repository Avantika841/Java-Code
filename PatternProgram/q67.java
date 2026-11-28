/*Q67. Write a java program to print this pattern.

	       A	 B	 C	 D	 E
	          A	   B   C   D
		         A	 B	 C
		           A   B
			         A                 */
					 
public class q67
{
	public static void main(String args[])
	{
		for(int i = 1 ; i <= 5; i++ )
		{
			char ch = 'A';
			for(int j = 1 ; j <= 9 ; j++)
			{
				if( j <= 10 - i && j >= i )
				{
					if( (j % 2 != 0  && i % 2 != 0 )||
					     (  i % 2 == 0 && j % 2 == 0))
					{
						System.out.print(ch);
						ch++;
					}
					else
					{
						System.out.print(" ");
					}
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}

