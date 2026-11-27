//Write a Java program to compute the sum of digits of an integer.

  public class q20{
   public static void main(String x[])
   {
     
     int  num= 123;
     int sum;

    int a= num % 10;                 //we get 3
    int b= (num/10) % 10;         //we get 2
    int c = num / 100;               //we get 1
    sum = a+b+c;
   
   System.out.println("Sum of digits of an integer:" +sum);
  }
 } 