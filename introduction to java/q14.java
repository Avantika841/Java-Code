// Write a Java program to swap two numbers using a third variable.

public class q14{
 public  static void main(String x[])
{
  int a=5, b=10;
  System.out.printf("before Swapping a=%d  b=%d :", a,b);

  int temp =a;
  a=b;
  b=temp;
 System.out.printf("after Swapping a=%d  b=%d ", a,b);

  }
}