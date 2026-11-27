

//Question 5: Write a Java program to count even & odd values from an array.

  import java.util.Scanner;

public class q5
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Size of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int evenCount = 0;
        int oddCount = 0;

        System.out.println("Enter Array Values : ");
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] % 2 == 0)
            {
                evenCount++;
            }
            else
            {
                oddCount++;
            }
        }

        System.out.println("Even count : " + evenCount);
        System.out.println("Odd count : " + oddCount);

        sc.close();
    }
}