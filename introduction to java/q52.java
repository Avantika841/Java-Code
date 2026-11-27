       //Write a Java program to check eligibility based on percentage and income.

         import java.util.Scanner;
          
         public class q52{
    
         public static void main(String args[]){
         
         Scanner sc = new Scanner (System.in);
         
          System.out.println( "Enter Percentage : " );
           int per = sc.nextInt();

          System.out.println( "Enter Income : " );
           int inc = sc.nextInt();

         String msg = (per >= 75 && inc <= 20000 )? "Eligible " : " Not Eligible ";
         System.out.println(msg);
      }
    }
