//Example: WAP rotate array by k element from right to left 

  public class qc2
  {
	  public static void main(String x[])
	  {
		   int a[]={1,2,3,4,5};
		   
		   //if we want output : 3 4 5 2 1 
		   
		   int k=3;
		   
		   int l=0;
		   int r=a.length-1;
		   
		   while(l<r)
		   {
			   int temp=a[l];
			   a[l]=a[r];
			   a[r]=temp;
			   l++;
			   r--;
		   }
		   
		    l=0;
		    r=k-1;
		   
		   while(l<r)
		   {
			   int temp=a[l];
			   a[l]=a[r];
			   a[r]=temp;
			   l++;
			   r--;
		   }
		   
		   
		   for(int i=0;i<a.length;i++)
		   {
			   System.out.println(a[i]);
		   }
	  }
  }