
         // Write a Java program to check whether a character is an alphabet, digit, or special character.

            import java.util.Scanner;

       public class q40 {

       public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character : ");
        char ch = sc.next().charAt(0);

        String result = (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z')  ? "Alphabet"   : (ch >= '0' && ch <= '9')  ? "Digit" : "Special Character";

        System.out.println(result);
    }
}