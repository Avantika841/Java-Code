/*Question 27: Write a java program to Check If a Number Is a Happy Number or Not.
Example : A number is called happy if it leads to 1 after a sequence of steps wherein each step
 number is replaced by the sum of squares of its digit, that is if we start with Happy Number and
 keep replacing it with digits square sum, we reach 1.
 
 
Examples

• 19 (Happy):
	• \(1^2 + 9^2 = 1 + 81 = 82\)
	• \(8^2 + 2^2 = 64 + 4 = 68\)
	• \(6^2 + 8^2 = 36 + 64 = 100\)
	• \(1^2 + 0^2 + 0^2 = 1 + 0 + 0 = \mathbf{1}\)
*/
import java.util.Scanner;
 public class q27 {
   public static void main(String args[]){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter a number");
   int num = sc.nextInt();
   
    while(num!=1 && num!=4){
     int sum = 0;

   while(num!=0)
   {
   int rem = num % 10;
   sum = sum + (rem * rem );
   num = num /10;
   }
  num=sum;
 }


if (num ==1)
  System.out.println("Happy Number");
  else 
  System.out.println(" Not Happy Number");
}
}

   
