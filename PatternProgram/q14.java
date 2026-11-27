


//Q14. Write a java program to print this pattern.
//
//			 *******
//			 ******
 //			 *****
 //			 ****
// 			 ***
// 			 **
// 			 *
// 			 **
// 			 ***
 //			 ****
// 			 *****
// 			 ******
// 			 *******


    public class q14{

    public static void main(String args []){

    for ( int i =7 ; i>=1 ; i--){
   
    for ( int j=1 ; j <=7 ; j++){
  
    if (j <= i)
 
    System.out.print("*      ");
}
  System.out.println("\n");
}

   for( int i =2 ; i<=7;i++){
  
    for(int j= 1 ; j <=7; j++){

    if( j<=i)
  System.out.print("*     ");
}
 System.out.println("\n");
}
   
}
}








