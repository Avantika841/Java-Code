

//Question 37: Write a Java program to compare two integers and determine whether the first number is
// greater than, smaller than, or equal to the second number.

import java.util.Scanner;

public class q37 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.println("Enter First number:");
        int num1 = sc.nextInt();

        System.out.println("Enter Second number:");
        int num2 = sc.nextInt();

        
        if ( num1 ==num2){
        System.out.println( "Equal");
        }
        else if ( num1>= num2 ){
        System.out.println( num1 + "is Greater");
        }
        else 
         {
        System.out.println( num2 + "is greater");
        }        

    }
}