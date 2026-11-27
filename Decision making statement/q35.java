

//Question 35: Check whether a given employee is eligible for bonus:

//Input: Years of service and salary.
//Logic: If service > 5 years, give 5% bonus.
//Output: Display bonus amount or no bonus.

 import java.util.Scanner;

 public class q35{

 public static void main(String args[]){

 Scanner sc = new Scanner (System.in);

 System.out.println(" Enter Your Salary :");
 int sal = sc.nextInt();

 System.out.println(" Enter Years of service :");
 int yr = sc.nextInt();

 if ( yr > 5)
{
 
 int bonus = sal * 5/100;
 System.out.println( "Bonus Amount: " +bonus);
 System.out.println("TotalSalary : " + (bonus+sal));
}
else
{
 System.out.println( "No Bonus");
} 
}
}


