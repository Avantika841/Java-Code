//Question 5: Write a Java program to check whether a number is divisible by 5 and 11 or not.

 import java.util.Scanner;
 
 public class q5{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Any Number :");
 int num = sc.nextInt();

 if (num % 5 ==0 && num % 11 ==0)
 {
  System.out.println(" it is divisible");
 }
  else 
{ 
 System.out.println("Not Divisible");
}

}

}