
//Question 23: Write a java program to Check Number Is Spy Number or Not.
//Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.

 
   import java.util.Scanner;
 
 public class q23{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Any Number :");
 int num = sc.nextInt(); //1214
 
 int a= num/1000;                           //1
 int b = (num % 1000)/100;             //2             
 int c = ((num %1000) %100)/10;   //1
 int d = ((num % 100) %10);            //4

  
int add = a + b + c + d;
int multi = a * b * c * d;

 if ( add == multi )
 {
  System.out.println(" Spy Number ");
 }
 else
   {
  System.out.println(" Not Spy Number ");
 }
 
}

}