//Write a Java program to convert days into years, months, and weeks.
 
 public class q18{
 public static void main(String x[])
{
  int days=400;

  int year = days/365; //it gives year

     days=days%365;  // here remaining 35 days after calculation.
     int months = days/30;  //it gives month 

     days=days%30;

  int weeks=days/7;
 int  remdays=days%7;

System.out.println("years:" +year);
System.out.println("Months:" +months);
System.out.println("Weeks:"+weeks);
System.out.println("Days:"+remdays);

}
}
