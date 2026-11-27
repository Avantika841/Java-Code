/*Q56. Write a java program to print this pattern.

			  	1
             1	   1
           1	2	 1
         1	 3    3   1
      1	   4	6	4	1           */
	  
public class q56
{
	public static void main(String [] arga)
	{
		for(int i=1; i<=5; i++)
		{
			boolean f = true;
			int num = 1;
			int b=0; 
			for(int j=1; j<=9; j++)
			{
				if(j<=i+4 && j>=6-i && f)
				{
					System.out.print(num+" ");
					
					f = false;
					
					num = num*(i-1-b)/(b+1);
					b++;
				}
				else
				{
					System.out.print("  ");
					f = true;
				}
				
			}
			System.out.println();
		}
	}
}


