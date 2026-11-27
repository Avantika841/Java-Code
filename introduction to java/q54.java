             // Write a Java expression using arithmetic and assignment operators to calculate net salary.

             import java.util.Scanner;
                
               public class q54{
               public static void main(String args[]){
  
                Scanner sc = new Scanner (System.in);
   
                System.out.println("Enter basic salary");
                double sal = sc.nextDouble();
       
                 double taxRate = sal * 12/100;
                 double netSal = sal - taxRate ;
               
                   System.out.println(" Net Salary is : " +netSal);
     
                 }
               }