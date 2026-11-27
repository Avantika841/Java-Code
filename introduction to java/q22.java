//Write a Java program to find the first and last digit of a three-digit number without using a loop.
 
  import java.util.*;
  public class q22
{
  public static void main( String x [])
  {
   System.out.println("Enter number :");
    Scanner sc = new Scanner(System.in);
     int num = sc.nextInt();
    int fdigit = num/100;
    System.out.println("First Digit : " +fdigit);

    int ldigit = num%10;
    System.out.println("Last Digit : " +ldigit);
}
}
     
     
  
   