                                      // Write a Java program to find the maximum between two numbers
                                  

                                     // Write a Java program to find the maximum between two numbers.

      import java.util.Scanner;

   public class q46 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int num1 = sc.nextInt();

        System.out.println("Enter second number : ");
        int num2 = sc.nextInt();

        int max = num1  > num2 ? num1 : num2;

        System.out.println("Maximum number is : " + max);
    }
}