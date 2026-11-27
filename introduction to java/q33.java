//Write a Java program to check whether a triangle is equilateral, isosceles, or scalene.

 import java.util.Scanner;

  public  class q33{
   public static void main(String args[]){
  
  Scanner sc = new Scanner ( System.in );

  System.out.println(" Enter first side : ");
  int s1 = sc.nextInt();

   System.out.println(" Enter second side : ");
  int s2 = sc.nextInt();
   
   System.out.println(" Enter third  side : ");
  int s3 = sc.nextInt();

  String  msg =  (s1==s2 && s2==s3 )? "equilateral " : s1==s2 || s1==s2 ? " isosceles ": "scalene" ;
  System.out.println(msg);
}
}
 
 