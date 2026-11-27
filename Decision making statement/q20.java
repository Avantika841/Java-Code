

//Question 20: Given a number, print Perfect Square if its square root is an integer, otherwise Not Perfect Square.
 
 import java.util.Scanner;

 public class q20{

 public static void main(String args[]){

 Scanner sc = new Scanner(System.in);

System.out.println("Enter Number");
 int a = sc.nextInt();

double result =Math.sqrt(a);
//System.out.println(result);
 if (result ==(int)result)
 {
 System.out.println("perfect square");
}
else
 {
 System.out.println(" Not perfect square");
}
 }
}
  