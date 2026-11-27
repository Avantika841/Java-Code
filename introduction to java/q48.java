    // Write a Java program to print Pass if marks are 40 or above, otherwise Fail.


import java.util.Scanner;

public class q48 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks: ");
        int marks = sc.nextInt();

        

        String result = (marks >= 40) ? " pass " : " fail " ;

        System.out.println(result);
    }
}