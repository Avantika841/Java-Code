

//Q10. Write a java program to print this pattern.
		
//                             *  *  *  *  *  *  *  *  *
//		      *  *  *  *  *  *  *
//		         *   *  *  *  *
//		              *  *  *
//			   *


  public class q10{

  public static void main(String args []){

  for (int  i= 1; i<=5 ; i++){

  for ( int j=1; j<i ; j++)
   {
     System.out.print("      ");    // gives spaces
   }

   for (int j=1 ; j <= 11 -(2*i); j++)
  {
    System.out.print("*     ");
  }

   System.out.println();
}

}
}
    
 