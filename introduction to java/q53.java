       
      // Write a Java program to print the larger digit between first and last digit of a three-digit number.

   
     import java.util.Scanner;
          
         public class q53{
    
         public static void main(String args[]){
         
         Scanner sc = new Scanner (System.in);
         
          System.out.println( "Enter three digit number : " );
           int num = sc.nextInt();

           int firstDigit = num/100;
           int secondDigit = num % 10;
          
           String  result = firstDigit >= secondDigit ? firstDigit + "is greater" : secondDigit + "is greater";

           System.out.println(result);
      }
    }
