//Q34. Write a java program to print this pattern.
//		    *
//                                *      *
//                            *  *  *  *  *
//                            *      *      *
//                            *  *  *  *  *
//                                *      *
//                                    *


     public class q34{

           public static void main( String args []) {

           for ( int i =1 ; i<=7 ; i++){

              for (int j =1; j<=5 ; j++) {
  
                if ( i==3 || i ==5 || j==4-i || j==2+i || (i==4 && j%2 !=0) || (i ==6 && j%2 ==0) || j==10-i)  //i==4+j
                    {
                       System.out.print("*  ");  
                     }
                 else
                      {
                       System.out.print("   ");  
                      }
                  }
                 System.out.println();
                }
             }
            }
