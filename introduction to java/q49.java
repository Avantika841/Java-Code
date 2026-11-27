// Given marks out of 100, print grade using nested ternary operators.

import java.util.Scanner;

public class q49 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks : ");
        int marks = sc.nextInt();

        String grade = marks >= 90  ? "A"   : marks >= 75    ? "B " : marks >= 60   ? "C"   : marks >= 40   ? "D" : "Fail";

        System.out.println("Grade : " + grade);
    }
}