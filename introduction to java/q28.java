// Write a Java program to calculate the net salary of an employee.
 import java.util.Scanner;
 public class q28{
   public static void main(String x[]){
    Scanner sc = new Scanner (System.in);   
   
   System.out.println("Enter Basic Salary");
   double sal = sc.nextDouble();
  
   double hra = sal * 10/100;
   double da = sal * 5/100;
   double tax = sal * 2/100;
   
  double netSal = sal + hra + da-  tax;
  System.out.println("Net salary of Employee is : " + netSal);
  }
}
   