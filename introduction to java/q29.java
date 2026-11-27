//Write a Java program to find quotient and remainder using arithmetic operators.
  
  import java.util.Scanner; 

   public class q29{
   public static void main(String args []){
   
    Scanner sc = new Scanner(System.in);

   System.out.println("Enter Any Number: " );
   int num = sc.nextInt();
   
  int q= num / 10;
  int rem = num % 10;
  
  System.out.println("Quotient : " + q);
  System.out.println("Remainder : " + rem);
 }
}
  
  
  
  