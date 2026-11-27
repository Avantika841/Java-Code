//Q_39. Write a java program to print this pattern.

//	5	*	5	*	5
//	4	*	4	*
//	3	*	3
//	2	*
//	1


   public class Q_39{
 
     public static void main(String args []){
     int k=5;
      for(int i=1 ; i<=5; i++){

         for (int j=5 ; j >= 1 ; j--){
 
           if ( j>=i )
         {
           	 if( j%2!=0) 
            	 {
               		System.out.print(k+" ");
             	 }
             	 else 
             	  {
               		System.out.print("* ");
             	 }
            }
           }
            System.out.println();
            k--;
            }
          }
        }