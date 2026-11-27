

//Question 28: Write a java program to find all roots of a quadratic equation using if else.
// How to find all roots of a quadratic equation using if else in java programming.
  

import java.util.Scanner;

public class q28 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a:");
        double a = sc.nextDouble();

        System.out.println("Enter b:");
        double b = sc.nextDouble();

        System.out.println("Enter c:");
        double c = sc.nextDouble();

        double d = (b * b) - (4 * a * c);
         System.out.println(d);
       

        if (d > 0) {

            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Root 1 = " + root1);
            System.out.println("Root 2 = " + root2);
        }

        else if (d == 0) {

            double root = -b / (2 * a);

            System.out.println("Root = " + root);
        }

        else {

            System.out.println("No real roots");
        }
    }
}