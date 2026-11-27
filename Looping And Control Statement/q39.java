/*Question 39: Write a Java program to check whether a given number is a Harshad number (i.e.divisible by the sum of its digits)
 for numbers from 1 to n.

Input:

n = 20

Output:

1 2 3 4 5 6 7 8 9 10 12 18 20

Explanation:

For example,
18 ? Sum of digits = 1 + 8 = 9
18 / 9 = 2 (divisible)
So 18 is a Harshad Number.*/


import java.util.Scanner;

public class q39
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++)
        {
            int num = i;
            int sum = 0;

            while(num > 0)
            {
                int rem = num % 10;
                sum = sum + rem;
                num = num / 10;
            }

            if(i % sum == 0)
            {
                System.out.print(i + " ");
            }
        }
    }
}
