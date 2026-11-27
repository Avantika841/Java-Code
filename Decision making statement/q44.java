

//Question 44: Calculate fine for library book return:
// Input: Number of days late
// Logic:
// Up to 5 days ? ?2/day
// 6–10 days ? ?3/day
// 11–30 days ? ?5/day
// More than 30 days ? Membership canceled + ?500 fine
// Output: Total fine + membership status.

 import java.util.Scanner;

 public class q44{
 public static void main( String args []){

 Scanner sc = new Scanner (System.in);

 System.out.println("Enter Number of days late");
 int days = sc.nextInt();
 int fine = 500;
 
 if (days <= 5)
 {
 System.out.println( "Total Fine : " +days * 2 );
 System.out.println("Membership Status :Active");
 }
else if(days >= 5 && days <=10)
 {
 System.out.println( "Total Fine : " +days * 3);
  System.out.println("Membership Status :Active");
 }
 else if(days >= 11 && days <=30)
 {
 System.out.println( "Total Fine : " +days * 5);
  System.out.println("Membership Status :Active");
 }
else
{
 System.out.println( "Membership Cancelled  and fine is :" +fine );
 }
}
}