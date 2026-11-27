//Q50. Write a java program to print this pattern.

//				1
//			2	2
//	    3	3	3
//	4	4	4	4
//      3	3	3	
//          2	2
 //             1


    public class q50
	{
		public static void main(String args [])
		{
			int n=1;
			for ( int i=1;i<=7 ;i++)
			{
				 
				for(int j=1;j<=4;j++)
				{
				    if((j>=5-i &&i<=4)||(i<=3+j && i>4))
					{
						  System.out.print(n +" ");
						 
				    }
					else
					{
						System.out.print("  ");
					}
					
				}	
				
				System.out.println();
				 n = (i<4) ? (n+1):(n-1);//1
		    }
		}
		
	}
	
	
