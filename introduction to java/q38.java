// Write a Java program to check whether a given year is a leap year or not.

 import java.util.Scanner;

public class q38 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a year : ");
        int year = sc.nextInt();

        String result = (year % 400 == 0 || year % 4 == 0 && year % 100 != 0)   ? "Leap Year"  : "Not a Leap Year";
        System.out.println(result);
    }
}