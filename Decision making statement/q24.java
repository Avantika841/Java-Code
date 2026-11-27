

 //Question 24: Write a java program to check whether a character is uppercase or lowercase alphabet.

   import java.util.Scanner;
 
 public class q24{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Any Character :");
 char ch = sc.next().charAt(0);

 if  (( ch>='A' && ch <='Z') )

  {
  System.out.println(" Uppercase");
 }
 else 
  {
  System.out.println(" Lowercase");
 }

}

}