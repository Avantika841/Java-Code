//Write a Java program to check whether a triangle is valid or not.

 import java.util.Scanner;

 public class q2{

  public static void main(String args []){

  Scanner sc = new Scanner(System.in);

 System.out.println("Enter Three triangle  :");
   int num1   = sc.nextInt();
   int num2   = sc.nextInt();
   int num3   = sc.nextInt();
 
  if(  (num1+num2 >num3 ) || ( num2 + num3 >num1) || ( num1 + num3 >num2) )
  {
   System.out.println("valid triangle");
  }
 else
 {
   System.out.println(" Not valid triangle");
 }
}
}
  
   
  

 
