/* Q55. Write a java program to print this pattern.

					1
                1	2	1	
            1	2	3	2	1
        1	2	3	4	3	2	1
 			1	2	3	2	1	
                1	2	1	
                    1                     */
					
public class q55
{
	public static void main(String args[])
	{
		for(int i = 1 ; i <= 7 ; i++)
		{    
	          int n = 1;
			  
			for(int j = 1 ; j <= 7 ; j++)
			{
				if( i <= 4 )
				{					
					if(j <= 3+i && j >= 5- i)
				   {
					System.out.print(n +" ");
					n = (j < 4 )? ++n : --n;
				   }
				 else
				  {
					System.out.print("  ");
				  }
				}
				else  if( j >= i - 3 && j <= 11-i)
					  {
						  System.out.print(n +" ");
						  n = (j < 4 )? ++n : --n;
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
					
					    
