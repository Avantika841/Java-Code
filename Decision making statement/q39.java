

//Question 39: Write a Java program to check whether a student is eligible for scholarship.

//Conditions:
  //Attendance >= 75 percent
  //Marks >= 80

  import java.util.Scanner;

public class q39 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.println("Enter Marks:");
        double m = sc.nextDouble();

         System.out.println("Enter Attendance in Percentage:");
        double a = sc.nextDouble();

        if ( m >=80 && a>=75){
        System.out.println("Eligible for Scholarship");
        }
        else
        {
        System.out.println("Not Eligible for Scholarship");
        }

    }
}