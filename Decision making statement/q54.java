
//Question 54: Write a program that takes a grade (A, B, C, D, F) as input and displays the corresponding remark using switch:
// A: Excellent     B: Good        C: Average                  D: Poor            F: Fail



import java.util.Scanner;

public class q54 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade (A, B, C, D, F): ");
        char grade = sc.next().charAt(0);

        switch (grade) {

            case 'A':
                System.out.println("Remark: Excellent");
                break;

            case 'B':
                System.out.println("Remark: Good");
                break;

            case 'C':
                System.out.println("Remark: Average");
                break;

            case 'D':
                System.out.println("Remark: Poor");
                break;

            case 'F':
                System.out.println("Remark: Fail");
                break;

            default:
                System.out.println("Invalid Grade");
        }
    }
}