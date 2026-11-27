

  // if we want output like : given array 1 2 3 4 5 
  //                          output    : 3 4 5 1 2
  
  
      //  array: 1 2 3 4 5
      // Output: 3 4 5 1 2

public class qc3
{
	public static void main(String args[])
	{
		int a[] = {1, 2, 3, 4, 5};
		int n = 2;
		
		for(int i = 0; i < n; i++)
		{
			int temp = a[0];
			
			for(int j = 0; j < a.length - 1; j++)
			{
				a[j] = a[j + 1];
			}
			
			a[a.length - 1] = temp;
		}
	
	System.out.println("After Rotating Array : ");
	for(int j = 0 ; j <a.length; j++)
	{
		System.out.print(a[j] +" ");
	}
	
  }
}
  
  
			 