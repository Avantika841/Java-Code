

//Q29. Write a java program to print this pattern.
//					*
//				*		*
//			*		*		*
//		*		*		*		*
//	*		*		*		*		*
//		*		*		*		*
//			*		*		*
//				*		*
//					*


                      
              public class q29{

  public static void main(String args []){
                
               
 	for (int  i = 1; i<=9; i++)
	{
                                   boolean flag=true;
   		for(int  j= 1 ; j<=9 ; j++ )
                             {
    
   			if   ((j>=6-i&&j<=4+i  && i<=5&& flag ) || ( j>= i-4 && j<=14-i && i>5 && flag))
			{
				System.out.print("*");
                                                            flag =false;
			}
    
 			else
			{
			System.out.print(" ");
                                                  flag=true;
			}
     
		}
		System.out.println();
	}
}

}

