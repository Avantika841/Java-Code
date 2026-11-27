
//Question 33: There is a JAR full of candies for sale at a mall counter. JAR has the capacity N,
// that is JAR can contain maximum N candies when JAR is full. At any point of time. JAR can have M number of
 //Candies where M<=N. Candies are served to the customers. JAR never remains empty as when the last k candies
// are left. JAR is refilled with new candies in such a way that JAR gets full.
//Write a code to implement the above scenario. Display JAR at the counter with the available number of candies. 
//Input should be the number of candies one customer can order at a point of time. Update the JAR after each 
//purchase and display JAR at Counter.

//Output should give the number of Candies sold and the updated number of Candies in JAR. If Input is more than
// candies in JAR, return: “INVALID INPUT”.
//Given,
//N=10, where N is NUMBER OF CANDIES AVAILABLE
//K =< 5, where k is the number of minimum candies that must be inside JAR ever.

import java.util.Scanner;

public class q33 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter capacity of jar:");
        int capacity = sc.nextInt();

        System.out.println("Enter number of candies sold:");
        int soldCandies = sc.nextInt();

        int remainingCandies = capacity - soldCandies;

        if (remainingCandies > 5) {

            System.out.println("Remaining candies: " + remainingCandies);

        } else {

            int candiesToAdd = capacity - remainingCandies;

            System.out.println("You have to add " + candiesToAdd + " candies");
            System.out.println("Now jar is full");
        }
    }
}





