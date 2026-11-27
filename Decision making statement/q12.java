

 //Question 12: Write a java program to read the age of a candidate and determine whether he is eligible to cast his/her own vote.

   import java.util.Scanner;
 
 public class q12{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter your Age :");
 int age = sc.nextInt();

 if (age >=18)
  {
   System.out.println("Eligible for vote");
  }
 else
  {
   System.out.println(" Not eligible for vote");
  }
 
}

}