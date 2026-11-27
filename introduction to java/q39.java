//Write a Java program to input an alphabet and check whether it is a vowel or consonant.

   import java.util.Scanner;

public class q39 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an alphabet : ");
        char ch = sc.next().charAt(0);

        String result = (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
                                    ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')  ? "Vowel" : "Consonant";

                       System.out.println(result);
    }
}