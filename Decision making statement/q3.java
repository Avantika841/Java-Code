
  //Write a Java program to check whether a triangle is equilateral, isosceles or scalene.
  
  import java.util.Scanner;
 
  public class q3{
  
  public static void main(String args []){

  Scanner sc = new Scanner (System.in);

  System.out.println("Enter Three side of Triangle ");

  int s1 = sc.nextInt();
  int s2 = sc.nextInt();
  int s3 = sc.nextInt();

 if (s1==s2 && s2 == s3)
  {
   System.out.println("Equilateral");
  }
 else if (s1==s2 || s2==s3 ||  s1==s3)
   {
     System.out.println("isosceles");
   }
else 
 {
  System.out.println("scalene");
}
}
}