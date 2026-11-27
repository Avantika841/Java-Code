//Question 2: Write a Java program to calculate the sum of all elements in an array.
   
    import java.util.Scanner;
    public class q2
	{
		public static void main(String args [])
		{
			Scanner sc = new Scanner(System.in);
			int arr [] = new int[5];
			int sum = 0;
			System.out.println("Enter Array Values:");
			for (int i = 0 ; i<arr.length ; i++)
			{
				arr[i] = sc.nextInt();
			}
			
			for (int i =0 ; i< arr.length ; i++)
			{
				
				sum = sum + arr[i];
			}
			System.out.println("Sum : " +sum);
		}
	}
	
	
			
			