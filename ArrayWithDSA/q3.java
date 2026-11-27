//Question 3: Write a Java program to display even & odd values from an array. 

   import java.util.Scanner;
  public class q3
  {
	  public static void main(String args [])
	  {
		 Scanner sc = new Scanner(System.in);
		 
		    System.out.println("Enter Size of array : ");
			   int n = sc.nextInt();
       
            System.out.println("Enter Array Values : ");
		   
		     int arr[] = new int[n];
			 
            for(int i = 0 ; i < arr.length ; i++)
			   {
            	 arr[i] = sc.nextInt();
			   }
			   
			 System.out.println("even Values : ");
		    for (int i =0 ;i < arr.length ; i++)
		    {
			  if ( arr[i] % 2 == 0)
			   {
				System.out.println(arr[i]);
			   }
			}
			System.out.println("odd Values : ");
			for (int i =0 ;i < arr.length ; i++)
			{
				if(arr[i] % 2 != 0)
			   {
				System.out.println(arr[i]);
			   }
		    }
	  }
  }