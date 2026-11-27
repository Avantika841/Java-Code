// Write a Java program to check whether a triangle is valid or not using its three angles
 
  import java.util.Scanner;
  
 public class q32{
  public static void main(String args[]){

  Scanner sc = new Scanner (System.in);
  
  System.out.println("Enter First Side : ");
  int s1 = sc.nextInt();
  
   System.out.println("Enter Second Side : ");
  int s2 = sc.nextInt();

   System.out.println("Enter Third Side : ");
  int s3 = sc.nextInt();

  String result = (s1 + s2 + s3 ==180) ? " valid triangle " : " invalid triangle " ;

  System.out.println(result);
}
}
