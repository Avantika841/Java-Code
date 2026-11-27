      

         // Write a Java program to accept two integers and check whether they are equal.

        import java.util.Scanner;

        public class q43 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int num1 = sc.nextInt();

        System.out.println("Enter second number : ");
        int num2 = sc.nextInt();

        String result =( num1 == num2) ? "Numbers are equal" : "Numbers are not equal";
        System.out.println(result);
    }
}