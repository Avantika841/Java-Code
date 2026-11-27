

//Question 49: CRED Credit Score

//To access CRED programs, a person needs to have a credit score of 750 or more.
//Given the present credit score X, determine whether the person can access CRED programs or not.
//If the credit score is 750 or more, print YES Otherwise, print NO.


import java.util.Scanner;

public class q49 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter credit score :");
        int X = sc.nextInt();

        if (X >= 750) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}