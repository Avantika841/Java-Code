
//Write a Java program to input cost price and selling price of a product and check profit or loss. 

import java.util.Scanner;
 
 public class q7{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Cost Price :");
 int cp = sc.nextInt();

 System.out.println("Enter Selling Price :");
 int sp = sc.nextInt();

 if (cp < sp )
 {
  System.out.println("Profit");
}
else
  {
  System.out.println("Loss");
  }

}

}