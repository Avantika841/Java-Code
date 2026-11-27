import java.util.*;
public class q49lr
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number :");
		int num = sc.nextInt();
		int temp = num, c=0;
		while(temp!=0)
		{
			c++;
			temp/=10;
		}
		
		int e=0, o=0;
		
		c = (c%2==0)?0:1;
		
		while(num!=0)
		{
			int a = num%10;
			if(c%2==0)
			{
				e+=a;
			}
			else
			{
				o+=a;
			}
			num/=10;
			c++;
		}
		int d =(e>o)?e-o:o-e;
		System.out.println(d+"   Differece ");
		System.out.println(e+"   even ");
		System.out.println(o+"   odd ");
	}
}

/*
int sum=0,add=0;
		for(int i=1; num!=0; i++)
		{
			int rem=num%10;
			if(i%2!=0)
			{
				sum+=rem;
			}
			if(i%2==0)
			{
				add+=rem;
			}
			num/=10;
		}
		if(sum>add)
		{
			int diff=sum-add;
			System.out.println("Differece :"+diff);
		}
		if(add>sum)
		{
			int diff=add-sum;
			System.out.println("Differece :"+diff);
		}
*/