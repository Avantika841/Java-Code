//Write a Java program to check whether a given number is even or odd
 
 import java.util.Scanner;
 
 public class q31{
   public static void main(String args []){

  Scanner sc = new Scanner (System.in);

  System.out.println("Enter a number :");
  int num = sc.nextInt();

  String msg = num % 2==0 ? "Number is even " : " Number is odd ";
 System.out.println(msg);

}
}
  