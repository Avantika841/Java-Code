/*Question 38: Write a java program to find all prime factors of a number.
Input:

Number = 20

Output:

Prime Factors: 2 2 5

Explanation:

20 = 2 * 2 * 5
All these factors are prime numbers.*/


import java.util.Scanner;

public class q38
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Any Number:");
        int num = sc.nextInt();

        int i = 2;  //start checking from 2 becoz the smallest prime number.

        System.out.print("Prime Factors: ");

        while(num > 1)
        {
            if(num % i == 0)
            {
                System.out.print(i + " ");
                num = num / i;
            }
            else
            {
                i++;
            }
        }
    }
}
