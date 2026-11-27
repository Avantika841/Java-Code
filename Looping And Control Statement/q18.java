

//Question 18: Write a java program to find the first and last digit of a number.

 import java.util.Scanner;

public class q18 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

       int digitLast = num % 10;
       System.out.println("Last-Digit :" +digitLast);

      while (num>9){
     
       num = num /10 ;
   
       }
      System.out.println("First - Digit :" +num);

    }
}