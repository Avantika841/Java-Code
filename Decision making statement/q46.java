

//Question 46: Chef is watching TV. The current volume of the TV is XX. Pressing the volume up button of the
// TV remote increases the volume by 11 while pressing the volume down button decreases the volume by 11.
// The chef wants to change the volume from XX to YY. Find the minimum number of button presses required
// to do so.
//Input Format
//• The first line contains a single integer TT - the number of test cases. Then the test cases follow.
//• The first and only line of each test case contains two integers XX and YY
// - the initial volume and final volume of the TV.
//Output Format
//For each test case, output the minimum number of times Chef has to press a button to change the volume from XX to YY.
//Constraints
//1<=T <=100
//1<=X<=Y<=100

import java.util.Scanner;

public class q46 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter X:");
        int X = sc.nextInt();

        System.out.println("Enter Y:");
        int Y = sc.nextInt();

        int difference = Y - X;

        if (difference % 11 == 0) {
            System.out.println("Minimum button presses: " + (difference / 11));
        }
        else {
            System.out.println("Minimum button presses: " + ((difference / 11) + 1));
        }
    }
}

