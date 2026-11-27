//Question 31: Write a java program to display 1 to nth Duck Number.


 import java.util.Scanner;
 
 public class q31
 {
	 public static void main(String args [])
	 {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter any number upto that we want duck number .");
		 int num = sc.nextInt();
		 
		 for(int i= 1 ; i <= num ; i++ )
		 {
			 int temp = i;
			 int duck = 0;
			 while( temp != 0)
			 {
				 
				 if(temp % 10 == 0 )
				 {
					duck++;
				 }
				 
				 temp /= 10;
			 }
			 if(duck >= 1)
			 {
				 System.out.println(i);
			 }
		 }
	 }
 }