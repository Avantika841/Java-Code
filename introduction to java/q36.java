//Write a Java program to check whether a character is an alphabet or not.

 

import java.util.Scanner;

public class q36 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Character : ");
        char ch = sc.next().charAt(0);

        String result = (ch>= 'A' && ch <= 'Z') || (ch>= 'a' && ch <= 'z') ? "Alphabet" : "Not Alphabet";

        System.out.println(result);
    }
}