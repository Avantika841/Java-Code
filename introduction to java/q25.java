// Write a Java program to check whether a number is palindrome or not.

  import java.util.Scanner;
  public class q25
 {
  public static void main(String x[])
{
   Scanner sc = new Scanner (System.in);
   System.out.println("Enter Number : ");
    int num = sc.nextInt();
    int a = num % 10; // first number
    int b =  (num /10) % 10;  //middle 
    int c = num /100 ;   //last
   
   int result = a * 100 + b *10 + c;
   String msg =( result == num) ? "Number is palindrome " : " number not palindrome";
    System.out.println(msg);
}
 }
     