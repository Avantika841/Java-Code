  

  //Question 8: Write a Java program to check whether a year is a leap year or not.

  import java.util.Scanner;
 
 public class q8{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Any Year :");
 int yr = sc.nextInt();

 if( (yr % 400 == 0) || (yr % 4 == 0 && yr % 100 != 0))
{
  System.out.println("leap year");
}
 else
 {
  System.out.println(" Not leap year");
 }

}

}