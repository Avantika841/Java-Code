
  //Question 4: Write a Java program to check whether a number is positive, negative or zero.
   
  import java.util.Scanner;
  
  public class q4{
 
  public static void main(String args[]){
 
   Scanner sc = new Scanner(System.in);

  System.out.println("Enter Number : ");

   int num  = sc.nextInt();

   if(num==0)
   {
     System.out.println("Zero ");
   }
  else if (num>0)
     {
     System.out.println("Positive ");
   }
  else 
     {
     System.out.println("Negative ");
   }
}
}
