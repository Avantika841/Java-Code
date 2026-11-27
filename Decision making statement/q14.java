//Question 14: Write a Java program to input the basic salary of an employee and calculate its Gross Salary according to the following rules.

//Basic Salary <= 10000:
//HRA = 20 percent
//DA = 80 percent

//Basic Salary <= 20000:
//HRA = 25 percent
//DA = 90 percent

//Basic Salary > 20000:
//HRA = 30 percent
//DA = 95 percent

   import java.util.Scanner;
 
 public class q14{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Salary:");
 int sal = sc.nextInt();

 if ( sal <= 10000)
  {
   int hra = sal * 20/100;
   int da = sal * 80/100;
   int  Gross_Salary = sal + hra + da ;
   System.out.println( " Gross Salary is :" +Gross_Salary);
  }
 if  (sal <=20000)
 {
   int hra = sal * 25/100;
   int da = sal * 90/100;
   int  Gross_Salary = sal + hra + da ;
   System.out.println( " Gross Salary is :" +Gross_Salary);
  }
 else 
  
 {
   int hra = sal * 30/100;
   int da = sal * 95/100;
   int  Gross_Salary = sal + hra + da ;
   System.out.println( " Gross Salary is :" +Gross_Salary);
  }

}

}