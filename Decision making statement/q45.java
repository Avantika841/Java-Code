

//Question 45: Write a Java program to compare the prices of two cab services and find which cab
// service is cheaper.

import java.util.Scanner;

 public class q45{

 public static void main(String args []){

 Scanner sc = new Scanner (System.in);

 System.out.println("Enter rate of first cab");
 int rs1 = sc.nextInt();

  System.out.println("Enter rate of second cab ");
 int rs2 = sc.nextInt();


 if( rs1<rs2)
{
 System.out.println("First  cab service is cheaper");
}
else
{
 System.out.println("Second cab service is cheaper");
}
}
}

 