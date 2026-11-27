
//Question 10: Write a java program to count the number of digits in a number

import java.util.Scanner;

public class q10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int no = sc.nextInt();

       int count = 0 ;
       
        while ( no !=0){
        
         no =no / 10 ;

          count ++;
        }
        System.out.println(count);

    }
}