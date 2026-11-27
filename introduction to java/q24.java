//Write a Java program to check whether a number is a Neon number or not.
 
 import java.util.*;
 public class q24
{ 
 public static void main(String x[])
{
   System.out.println("Enter Number : ");
   Scanner sc = new Scanner(System.in);
   int num = sc.nextInt();
  int sqr = num*num;
  int n1 = sqr/10;
  int n2 = sqr %10;
  int total = n1 + n2;
  String msg = total ==num ? "Number is Neon " : " Number is not Neon" ;
 System.out.println(msg);
  
  }
}