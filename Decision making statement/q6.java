 

       // Question 6: Write a Java program to check whether a character is alphabetic or not.


    import java.util.Scanner;
 
   public class q6{

   public static void main(String args []){

      Scanner sc =new Scanner (System.in);

      System.out.println("Enter Any Character:");
         char ch = sc.next().charAt(0);

      if ( ( ch >='A' && ch<='Z') || ( ch >='a' && ch<='z') )
       {
         System.out.println("Alphabet");
       }
     else 
       {
        System.out.println(" Not Alphabet");
       }
 
   }

}