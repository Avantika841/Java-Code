//Q39. Write a java program to print this pattern.


//                                       1
//                                  1         2
//                              1        2       3
//                         1        2        3      4
//                      1      2         3       4    5


public class q39 {

    public static void main(String args[]) {

        for (int i = 1; i <= 5; i++) {
             int n=1;
            for (int j = 1; j <= 9; j++) {

                 if ( j>=6-i&&j<=4+i)
                 {
                      if((i%2==0&&j%2==0)||(i%2!=0&&j%2!=0))
                      {
                            System.out.print(n);
                              n++;
                       }
                      else
                         {
                            System.out.print("   ");
                       }
                  }
                 else
                     {
                    System.out.print("  ");
                      }
            }

            System.out.println();
        }
    }
}