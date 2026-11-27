/*Question 45: Write a Java program to print all Pronic numbers between 1 and n.
A Pronic number is the product of two consecutive integers, i.e., n(n+1).
Example: 2 (1*2), 6 (2*3), 12 (3*4) etc.
Explanation:
Use a loop to check for each number from 1 to n. For each, use another loop to find if it can be expressed as x*(x+1).*/

import java.util.Scanner;

public class q45
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++)  
        {
            for (int j = 1; j < i; j++)
            {
                if (j * (j + 1) == i)
                {
                    System.out.println(i);
                    break;
                }
            }
        }

        sc.close();
    }
}

