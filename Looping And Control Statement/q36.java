/*Question 36: Write a java program to find HCF (GCD) of two numbers.
Input:

Number1 = 12
Number2 = 18

Output:

HCF = 6

Explanation:

6 is the largest number that divides both 12 and 18 without remainder.
Therefore, HCF is 6. */


import java.util.Scanner;

public class q36
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number 1:");
        int num1 = sc.nextInt();

        System.out.println("Enter Number 2:");
        int num2 = sc.nextInt();

        int hcf = 1;

        for(int i = 1; i <= num1 && i <= num2; i++)
        {
            if(num1 % i == 0 && num2 % i == 0)
            {
                hcf = i;
            }
        }

        System.out.println("HCF = " + hcf);
    }
}


