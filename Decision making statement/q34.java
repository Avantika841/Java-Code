

//Question 34: There are n monkeys sitting on the branches of a tree. Travelers offer bananas and peanuts to the monkeys.

//Each monkey can eat either:
//- k bananas, or
//- j peanuts.

//One monkey comes down at a time, finishes eating, and does not return to the tree. If the remaining bananas are less than k or the remaining peanuts are less than j,
// one last monkey can still come down and eat the remaining food.
//Write a Java program to input n, k, j, m, and p, and calculate the number of monkeys left on the tree.

//Where:
//n = Total number of monkeys
//k = Number of bananas eaten by one monkey
//j = Number of peanuts eaten by one monkey
//m = Total number of bananas
//p = Total number of peanuts


import java.util.Scanner;

public class q34 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total number of monkeys: ");
        int totalMonkeys = sc.nextInt();

        System.out.println("Enter total number of bananas: ");
        int totalBanana = sc.nextInt();

        System.out.println("Enter total number of peanuts: ");
        int totalPeanuts = sc.nextInt();

        System.out.println("Enter number of bananas eaten by one monkey: ");
        int eatenBanana = sc.nextInt();

        System.out.println("Enter number of peanuts eaten by one monkey: ");
        int eatenPeanuts = sc.nextInt();


        int  totalMonkeysEating = (totalBanana / eatenBanana)+ (totalPeanuts / eatenPeanuts);

        int monkeysLeft =  totalMonkeys - totalMonkeysEating;

      
        System.out.println("Number of monkeys left on tree: " + monkeysLeft);

    }
}