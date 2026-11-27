
/*Q57. Write a java program to print this pattern.

	    		   1
   		       1       1
    		1   		  1
 	     1     		         1
      1 	2	   3	   4	1           */

public class q57
{
	public static void main(String args [])
	{
		
		for(int i = 1 ; i <= 5 ; i++)
		{
			int n = 1;
			
			for(int j = 1 ; j <= 9 ; j++)
			{
				if(i <= 4)
				{
					if(  j == 6 -i || j == 4 +i )
					{
						System.out.print("1 ");
					}
					else
					{
						System.out.print("  ");
					}
				}
				else
				{
			       if ( j % 2 != 0)
		          {
			       System.out.print(n +" ");
				   n++;
		          }
		        else
		          {
			       System.out.print("  ");
		          }
				}
			}
			System.out.println();
		}
	}
}