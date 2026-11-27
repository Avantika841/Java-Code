/*Question 37: Write a java program to find LCM of two numbers.

Input:

Number1 = 12
Number2 = 18

Output:

LCM = 36

Explanation:

LCM is the smallest number that is divisible by both 12 and 18.
36 is divisible by both numbers.*/


import java.util.Scanner;

public class q37
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number 1:");
        int num1 = sc.nextInt();

        System.out.println("Enter Number 2:");
        int num2 = sc.nextInt();

        int max = (num1 > num2) ? num1 : num2;

        for(int i = max; ; i++)
        {
            if(i % num1 == 0 && i % num2 == 0)
            {
                System.out.println("LCM(least common multiple) = " + i);
                break;
            }
        }
    }
}
