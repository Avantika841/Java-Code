/*Q66. Write a java program to print this pattern.

			 A
	     A       B
	 A	     B	    C
  A	     B	     C	    D
A	 B  	 C   	D	   E     */
 
 public class q66
 {
	 public static void main(String args [])
	 {
		 for(int i = 1 ; i <= 5 ; i++)
		 {
			 char ch = 'A';
			 for(int j = 1 ; j <= 9; j++ )
			 {
				 if( j <= 4 + i && j >= 6 - i)
				 {
					  if((i%2==0&&j%2==0)||(i%2!=0&&j%2!=0))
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