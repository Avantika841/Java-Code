
//Question 29: Write a Java program to input electricity units consumed and calculate the total electricity bill according to the following rules.

//Billing Rules:
//For the first 50 units:
//Rs. 0.50 per unit
//For the next 100 units:
//Rs. 0.75 per unit
//For the next 150 units:
//Rs. 1.20 per unit
//For units above 250:
//Rs. 1.50 per unit

//After calculating the bill, add a surcharge of 20 percent.

import java.util.Scanner;

public class q29 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter electricity units:");
        double u = sc.nextDouble();

        double bill;

        if (u <= 50) {
            bill = u * 0.50;
        }

        else if (u <= 150) {
            bill = (50 * 0.50) + ((u - 50) * 0.75);
        }

        else if (u <= 250) {
            bill = (50 * 0.50) + (100 * 0.75)
                    + ((u - 150) * 1.20);
        }

        else {
            bill = (50 * 0.50) + (100 * 0.75)  + (100 * 1.20)  + ((u - 250) * 1.50);
        }

        double surcharge = bill * 20 / 100;

        double totalBill = bill + surcharge;

        System.out.println("Electricity Bill = " + bill);
        System.out.println("Surcharge = " + surcharge);
        System.out.println("Total Electricity Bill = " + totalBill);
    }
}