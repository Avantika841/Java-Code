//Question 47: Pooja would like to withdraw X $US from an ATM. 
//The cash machine will only accept the transaction if X is a multiple of 5, and Pooja's account balance 
//has enough cash to perform the withdrawal transaction (including bank charges).
// For each successful withdrawal the bank charges 0.50 $US.
//Calculate Pooja's account balance after an attempted transaction.
//Input
//Positive integer 0 < X <= 2000 - the amount of cash which Pooja wishes to withdraw. 
//Nonnegative number 0<= Y <= 2000 with two digits of precision - 
//Pooja's initial account balance. 
//Output
//Output the account balance after the attempted transaction, 
//given as a number with two digits of precision. If there is not enough money in the account to
// complete the transaction, output the current bank balance.


import java.util.Scanner;

public class q47 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter withdrawal amount:");
        int X = sc.nextInt();

        System.out.println("Enter account balance:");
        double Y = sc.nextDouble();

        if (X % 5 == 0 && Y >= X + 0.50) 
        {
              double Z = Y - X - 0.50;
           System.out.println("Account Balance: " +Z);
        }
       else
        {
         System.out.println("Account Balance:" + Y);
       }
    }
}