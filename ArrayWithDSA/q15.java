/*Question 15: Write a java program to find common elements between two arrays.

Array1 = {1, 2, 3, 4, 5}
Array2 = {3, 4, 5, 6, 7}
Output : Common elements = {3, 4, 5}*/


import java.util.Scanner;

public class q15
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size : ");
        int s = sc.nextInt();

        int a[] = new int[s];
        int b[] = new int[s];

        System.out.println("Enter first array elements : ");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second array elements : ");
        for(int j = 0; j < b.length; j++)
        {
            b[j] = sc.nextInt();
        }

        System.out.println("Common elements are : ");
s
        for(int i = 0; i < a.length; i++)
        {
            for(int j = 0; j < b.length; j++)
            {
                if(a[i] == b[j])
                {
                    System.out.println(a[i]);
                    break;
                }
            }
        }
    }
}