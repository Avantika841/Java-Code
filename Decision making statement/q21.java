

//Question 21: Write a java program to check whether a number is neon or not neon without using loop.

import java.util.Scanner;

 public class q21{

public static void main(String args []){

 Scanner sc = new Scanner(System.in);

System.out.println("Enter Any Number");
int num = sc.nextInt();

int sqr = num * num;
int q = sqr /10;
int rem = sqr %10;

 int sum= q+rem;
 
String s= num==sum ? "neon number" : "not neon ";
System.out.println(s);

}
}
 