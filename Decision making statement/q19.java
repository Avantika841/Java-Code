

 //Question 19: Given a score out of 100, print Excellent (?90), Good (?75), Average (?50), Poor (< 50) 
  //— using nested ternary operators.

 import java.util.Scanner;

 public class q19{
 public static void main(String args[]){

 Scanner sc = new Scanner (System.in);

System.out.println("Enter Your Score");
int s = sc.nextInt();

  String r = s>=90 ?   "excellent"  :  s>=75 ? "good" : s>=50 ? "Average" : "Poor";
  System.out.println(r);
}
}