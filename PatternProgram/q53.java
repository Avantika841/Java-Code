/*Q53.  Write a java program to print this pattern.

	1	2	3	4	5
	6			7
	8		9
	10	11
	12                  */
	
	public class q53
	{
		public static void main(String args [])
		{
			 int n =1;
			for (int i = 5 ;i >= 1 ; i--)
			{
				for(int j =1 ; j <= i ; j++)
				{
					 
					if( i==5 || j==1 || i==j)
					{
						System.out.print(n + " ");
						n=n+1;
					}
					else
					{
						System.out.print("  ");
					}
					
				}
				System.out.println();
				
			}
		}
	}
					
		
