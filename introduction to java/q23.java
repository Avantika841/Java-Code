//Write a Java program to calculate the sum of the first and last digit without using a loop.

  import java.util.*;
public class q23 {
  public static void main(String x[])
{
  System.out.println("Enter a number : ");
  Scanner sc = new Scanner (System.in);
  int num = sc.nextInt();
  int fdigit =  num/100;
  int ldigit = num%10;
 int sum = fdigit + ldigit;
 System.out.println("Sum is : " + sum);
}
}
