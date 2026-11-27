

//Question 48: Ezio can manipulate at most XX number of guards with the apple of Eden.
//Given that there are a YY number of guards, predict if he can safely manipulate all of them.
//Input Format
//The first line will contain TT, the number of test cases. Then the test cases follow. Each test case contains a single line of input, two integers XX 
//and YY. Output Format
//For each test case, print text {YES} YES if it is possible for Ezio to manipulate all the guards. Otherwise, print text {NO} NO.
//You may print each character of the string in uppercase or lowercase
//(For example, the strings text {Yes} YeS, text {yEs} yEs, \text {yes}yes and \text {YES}YES will all be treated as identical).
//Constraints
//1<=T<=100
//1<=X<=Y

import java.util.Scanner;

public class q48 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter X:");
        int X = sc.nextInt();

        System.out.println("Enter Y:");
        int Y = sc.nextInt();

        if (X >= Y) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}