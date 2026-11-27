//Question 16: Write a java program to find power of a number.

import java.util.Scanner;

public class q16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a base:");
        int base = sc.nextInt();

        System.out.println("Enter a index:");
        int index = sc.nextInt();

        int temp = 1;

       while ( index != 0){
        temp = temp * base ;
        --index;
       }
     System.out.println("Power is : " +temp);
    }
}