/*Question 43: Write a Java program to check whether a given number is a Disarium Number or not.

A Disarium number is a number in which the sum of its digits raised to their respective positions 
is equal to the original number.

Example:
1,9,89, 135 ,175,518, is a Disarium Number because:

1^1 + 3^2 + 5^3 = 1 + 9 + 125 = 135


Number = 135

Output:
Disarium Number

Explanation:
Calculate the sum of digits raised to their respective positions.

1^1 + 3^2 + 5^3 = 135

Since the sum is equal to the original number, it is a Disarium Number*/


import java.util.Scanner;

public class q43
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;
        int sum = 0;

        while(temp > 0)  //it gives how many digits in number. 135 ====> (3digits)
        {
            count++;
            temp = temp / 10;
        }

        temp = num;

        while(temp > 0)
        {
            int rem = temp % 10;  //135 % 10 ===> 5
            int power = 1;

            for(int i = 1; i <= count; i++)  //here count value is going to 3 becoz we calculate first  
            {
                power = power * rem;  //5 === 125 becoz of three times loop run.
            }

            sum = sum + power;  //0 + 125 ==>125 first time
            count--;            // count from 3 to now its 2  then 1 
            temp = temp / 10;   // 135/10 ===> gives 13 
        }

        if(sum == num)
        {
            System.out.println("Disarium Number");
        }
        else
        {
            System.out.println("Not a Disarium Number");
        }
    }
}
