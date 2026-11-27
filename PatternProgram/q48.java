// Q48. Write a java program to print this pattern.

	// 1
	// 2	*	2
	// 3	*	3	*	3
	// 4	*	4	*	4	*	4
	// 3	*	3	*	3
	// 2	*	2
	// 1 

       public class q48
	   {
		   public static void main(String args [])
		   {
			   int n = 1;
			   int n1=1;
			   for ( int i = 1 ; i <= 7 ; i++)
			   {
				   for (int j = 1 ; j <=n ; j++)
				   {
					   if ( j % 2 != 0 )
					   {
						   System.out.print(n1 +" ");
					   }
					   else
					   {
						   System.out.print("* ");
					   }
				   }
				   n1=(i<4)?n1+1:n1-1;
				   System.out.println();
				   n=( i< 4)?n + 2:n-2;
			   }
		   }
	   }
					   
					   