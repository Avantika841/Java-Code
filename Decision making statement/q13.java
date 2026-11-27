

//Question 13: Write a java program to accept two integers and check whether they are equal or not.

  import java.util.Scanner;
 
 public class q13{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter First  Number :");
 int num1 = sc.nextInt();
 
 System.out.println("Enter Second  Number :");
 int num2 = sc.nextInt();

if ( num1 == num2)
 {
  System.out.println("Equal");
 }
 else
 {
  System.out.println("Not Equal");
  }
}

}