/*Question 23: Write a Java program to find the Majority Element of an array.
A majority element in an array of size n is an element that appears more than n/2 times.
 There can be at most one majority element in the array.*/
 
 import java.util.*;
 
 public class q23
 {
	 public static void main(String args[])
	 {
		 Scanner sc = new Scanner(System.in);
		 int s = sc.nextInt();
		 
		 int a[] = new int[s];
		 
		 System.out.println("Enter Array Element : ");
		 for(int i = 0 ; i < a.length ; i++)
		 {
			 a [i] = sc.nextInt();
		 }
		 
		 Arrays.sort(a);                  /* that arranges array elements in ascending order 
		                                       (smallest to largest).
                                             Arrays = Predefined class in Java.
                                             sort() = Method used to sort array elements.
                                                  a = Name of your array.    */                                               
		 int count = 1;
		 boolean f = false;
		 
		 for(int i = 0 ; i < a.length-1 ; i++)
		 {
		  if(a[i] == a[i+1])
		  {
			 count++;
		  }
		  else
		  {
			  count = 1 ;
		  }
		  
		  
		  if(count > s/2)
		  {
			  f= true;
			  System.out.println("Majority Element: " + a[i]);
               break;
		  }
	 }
		 
		 if(f == false)
		 {
			System.out.println(" Not majority element"); 
		 }
	 }
 }