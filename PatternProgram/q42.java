//Q42. Write a java program to print this pattern.

//	1	2	3	4	5
//	6	7	8	1	2
//	3	4	5	6	7
//	8	1	2	3	4	
//	5	6	7	8	1


          public class q42{

           public static void main (String args []){
                     int n =1;

               for ( int i =1;i<=5 ; i++){
                   
                       
                 for ( int j =1; j<=5 ; j++){
                 System.out.print(n +"   ");
                     n++;
                     if (n>8)
                     {
                          n=1;
                      }
                   }
                  System.out.println();
                 }
                }
                }
                 
                      
   
                   