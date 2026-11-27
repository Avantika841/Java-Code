// Write a Java program to check whether a number is a Spy number.
   import java.util.Scanner;

   public class q26 {
    public static void main(String x[]) {

        Scanner sc  = new Scanner ( System.in );
        System.out.println("Enter Number : ");
        int num = sc.nextInt();

        int a = num % 10;          // last digit
        int b = (num / 10) % 10;   // middle digit
        int c = num / 100;         // first digit

        int sum = a + b + c;
        int product = a * b * c;

        String msg = (sum == product)? "Spy Number  " : "Not a Spy Number" ;
        System.out.println(msg);
    }
}