// Write a Java program to calculate gross salary based on basic salary conditions.

import java.util.Scanner;

public class q44 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Basic Salary : ");
        double basic = sc.nextDouble();

        double hra = (basic <= 10000)  ? basic * 20 / 100  : (basic <= 20000)   ? basic * 25 / 100  : basic * 30 / 100;

        double da = (basic <= 10000) ? basic * 80 / 100  : basic <= 20000   ? basic * 90 / 100   : basic * 95 / 100;

        double grossSalary = basic + hra + da;

        System.out.println("Gross Salary : " + grossSalary);
    }
}