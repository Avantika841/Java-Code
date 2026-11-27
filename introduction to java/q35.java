// Write a Java program to check whether a number is divisible by both 5 and 11.

 import java.util.Scanner;
 
 public class q35{
  
  public static void main( String args [] ) {
  
  Scanner sc = new Scanner (System.in);
  
  System.out.println("enter a number : " );
  int num = sc.nextInt();

  String result = (num % 5 ==0 && num % 11==0) ? "divisible by 5 and 11 " : " not divisible by 5 and 11 " ;

  System.out.println(result);

}
}

