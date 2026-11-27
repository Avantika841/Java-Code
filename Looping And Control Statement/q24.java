
//Question 24: Write a java program to Check Number Is Strong Number or Not.
//Example : A strong number is one in which the factorial of the digits equals the number itself. 1, 2, 145.

import java.util.Scanner;

public class q24 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;
       while(num != 0){
        int rem= num %10;
        int fact =1;
       
      for (int  i =1;i<=rem;i++)
    {
       
        fact = fact *i;
     }
     
     sum =sum+fact;
    num =num /10;
}
 if( sum == temp)
 {
  System.out.println("Strong Number");
}
 else
{
  System.out.println("Not Strong Number");
}

    }
}
       