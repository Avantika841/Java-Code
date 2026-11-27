// Write a Java program to check whether a number is a multiple of both 3 and 5.

 import java.util.Scanner;
 
 public class q30{
   public static void main(String args []){

   Scanner sc = new Scanner ( System.in);

  System.out.println("Enter a Number : ");
  int num = sc.nextInt();
 
  String result = ( num%3==0  &&  num%5==0 )  ? "number is multiple of both " : " number is not multiple ";
  System.out.println(result);
}
}
  