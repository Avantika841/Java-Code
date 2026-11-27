

//Question 59: Develop a program to simulate a basic banking menu:
//1: Deposit
//2: Withdraw
//3: Check Balance
//4: Exit
//Use a switch to handle user choice and print appropriate messages.


import java.util.Scanner;

public class q59 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 1000;
        int choice;
        double amount;

        System.out.println("===== Banking Menu =====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter deposit amount: ");
                amount = sc.nextDouble();

                balance = balance + amount;

                System.out.println("Amount deposited successfully.");
                System.out.println("Current Balance = " + balance);
                break;

            case 2:
                System.out.print("Enter withdrawal amount: ");
                amount = sc.nextDouble();

                if (amount <= balance) {
                    balance = balance - amount;

                    System.out.println("Amount withdrawn successfully.");
                    System.out.println("Current Balance = " + balance);
                } else {
                    System.out.println("Insufficient balance.");
                }
                break;

            case 3:
                System.out.println("Current Balance = " + balance);
                break;

            case 4:
                System.out.println("Thank you for using our banking service.");
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }
}