//Q32. Write a java program to print this pattern.

//*
//# #
//* * *
//# # # #
//* * * * *
//# # # # # #

                public class Q_32 {
  
                   public static void main(String args [])
                      {
                        for ( int i=1;i<=6;i++)
                          {
                             for ( int j=1 ;j<=i;j++)
                               {
                                  if ( i % 2==0  && j<=i)
                                   {
                                       System.out.print("#  ");
                                    }
                                   else
                                     {
                                       System.out.print("*  ");
                                      }
                                  }
                                  System.out.println();
                              }
                            }
                           }
                                    