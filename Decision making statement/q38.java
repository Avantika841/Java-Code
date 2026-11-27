
//Question 38: Write a Java program to check whether a given month number is valid and display the corresponding season.

//Explanation:
//The program checks the month number and maps it to a season as follows:
//December (12), January (1), February (2) : Winter
//March (3), April (4), May (5) : Spring
//June (6), July (7), August (8) : Summer
//September (9), October (10), November (11) : Autumn

import java.util.Scanner;

public class q38 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter a month:");
        int month = sc.nextInt();

        if ( month ==12 || month == 1|| month ==2){
         System.out.println("Winter");
        }
         else  if ( month ==3 || month == 4|| month ==5){
         System.out.println("Spring");
        }
        else  if ( month ==6 || month == 7|| month ==8){
         System.out.println("Summer");
        }
         else if   ( month ==9 || month == 10|| month ==11){
         System.out.println("Autumn");
        }
        else {
            System.out.println("Invalid month");
}

    }
}