         
        
              
              // Write a Java program to check whether a person is eligible to vote.

             import java.util.Scanner;

            public class q42 {

                 public static void main(String args[]) {

                      Scanner sc = new Scanner(System.in);

                         System.out.println("Enter your age : ");
                         int age = sc.nextInt();

                      String result = age >= 18   ? "Eligible to vote"   : "Not eligible to vote";

                      System.out.println(result);
                    }
                 }