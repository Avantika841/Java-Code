//Question 14: Write a java program to remove duplicated values from arrays


import java.util.Scanner;

public class q14
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size : ");
		int s = sc.nextInt();
		
		int a[]= new int[s];
		
		System.out.println("Enter array Element : ");
		for(int i=0 ; i< (a.length); i++)
		{
			a[i]= sc.nextInt();
		}

        System.out.println("Array after removing duplicates:");

        for(int i = 0; i < a.length; i++) 
        {
            boolean duplicate = false;

  
            for(int j = 0; j < i; j++)
            {
                if(a[i] == a[j])
                {
                    duplicate = true;
                    break;
                }
            }
            if(duplicate == false)
            {
                System.out.print(a[i] + " ");
            }
        }
    }
}
		
		