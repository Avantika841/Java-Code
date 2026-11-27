
 //Question 26: Write a Java program to accept the height of a person in centimeters and categorize the person according to their height.

//Rules:

//If Height < 150.0:
//The person is Dwarf.

//If Height >= 150.0 and Height < 165.0:
//The person is of average height.

//If Height >= 165.0 and Height <= 195.0:
//The person is taller.


  import java.util.Scanner;
 
 public class q26{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter your Height in centimeters :");
 float h = sc.nextFloat();

 if ( h < 150 )
{
  System.out.println(" The Person is Dwarf");
 }
 else if ( h >= 150 && h <165.0 )
{
  System.out.println(" The Person is of  Average Height");
 }
 else if (h >= 165.0 && h <= 195.0)
{
  System.out.println(" The Person is Taller");
 }
 else 
 {
  System.out.println(" Exceptionally tall");
 }
 
}

}