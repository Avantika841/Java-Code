// Write a Java program to check whether a number is positive, negative, or zero.

  import java.util.Scanner;
 
 public class q34{
  public static void main(String args []){

  Scanner sc = new Scanner (System.in );
  
  System.out.println("Enter a number : ");
  int num = sc.nextInt();

  String msg = num>0 ? "positive " :  num==0 ? "zero " : "negative" ;
  System.out.println(msg);
}
}