

//Question 22: Write a java program to check whether a number is palindrome or not.

import java.util.Scanner;

public class q22{

public static void main(String args []){

Scanner sc = new Scanner(System.in);

System.out.println("Enter Any Number");

int num = sc.nextInt();

int a = num/100;
int b = (num/10) % 10 ;
int c = num % 10;

int result = a* 100 + b * 10 + c;
if (result==num)
{
 System.out.println("Palindrome Number");
}
else
{
 System.out.println("Not Palindrome Number");
}
}
}


