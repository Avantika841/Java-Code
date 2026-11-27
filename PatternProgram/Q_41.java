//Q41. Write a java program to print this pattern.

//	1
//	3	3	3
//	5	5	5	5	5	
//	3	3	3
//	1


          public class Q_41{

              public static void main(String args []){
                          int n =1;
                   for (int i =1 ; i <=5 ; i++){
                   
 
                       for ( int j=1 ;j<=n; j++)
                        {
                          System.out.print(n +" ");
                        }
                         System.out.println();
                         
                               if(i<3)
                                {
                                    n=n+2;
                                 }
                                else
                                {
                                   n=n-2;
                                 }
                         }
                      }
                    }

                          