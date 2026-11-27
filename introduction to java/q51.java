  
         //Write a Java program to find the middle value among three distinct integers using            ternary operator.

     import java.util.Scanner;
        
       public class q51{
       public static void main(String args []){

       Scanner sc = new Scanner(System.in);
     
        System.out.println("Enter first number : ");
            int a = sc.nextInt();
        
        System.out.println("Enter second number : ");
            int b = sc.nextInt();

         System.out.println("Enter third number : ");
            int c = sc.nextInt();

        int middle = (a > b)
                ? ((b > c) ? b : ((a > c) ? c : a))
                : ((a > c) ? a : ((b > c) ? c : b));

        System.out.println("Middle value = " + middle);
    }
}
     
     
   