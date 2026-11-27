

//Question 41: Classify temperature reading:
// Input: Temperature in Celsius
//Logic:
// <0 ? Freezing
//0–20 ? Cold
//21–35 ? Warm
// 35 ? Hot


import java.util.Scanner;

public class q41 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a temperature i celsius:");
        double temp = sc.nextDouble();

         if (temp < 0)
       { 
        System.out.println("Freezing");
        }
        else if ( temp >=0 && temp <= 20){ 
        System.out.println("Cold");
        }
        else if ( temp >=21 && temp <= 35){ 
        System.out.println("Warm");
        } 
       else 
        System.out.println("Hot");

    }
}