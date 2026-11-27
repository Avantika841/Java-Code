import java.util.*;

public class t1
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		 int s = sc.nextInt();
		  int r = sc.nextInt();
		 
		int a[] = new int[s];
		int b[] = new int[r];
		
		for(int i = 0 ; i < a.length ; i++)
		{
			 a[i] = sc.nextInt();
		}
		for(int i = 0 ; i < b.length ; i++)
		{
			 b[i] = sc.nextInt();
		}
		
		for(int i = 0 ; i< a.length ; i++)
		{
			for(int j = 0 ; j < b.length ; j++)
			{
				if(a[i] == b[j])
				{
					System.out.print(a[i]);
				}
			}
		}
		
	}
}