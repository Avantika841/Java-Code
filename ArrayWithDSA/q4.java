//Question 4: Write a Java program to display even & odd index values from an array.

   import java.util.Scanner;
  public class q4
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
			  //here it gives even index  
			 System.out.println("even Values : ");
		    for (int i =0 ;i < arr.length ; i++)
		    {
			  if ( arr[i] % 2 == 0)
			   {
				System.out.println(i);
			   }
			}
			
			//here it give odd index
			System.out.println("odd Values : ");
			for (int i =0 ;i < arr.length ; i++)
			{
				if(arr[i] % 2 != 0)
			   {
				System.out.println(i);
			   }
		    }
	  }
  }