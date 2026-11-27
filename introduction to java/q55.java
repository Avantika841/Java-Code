                
    //Write a Java program to determine bonus based on performance rating.
                         
       import java.util.Scanner;

     public class q55 {

     public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        
         System.out.println("Enter Salary : " );
           int sal = sc.nextInt();

          System.out.println("Enter Performance Rating : " );
           int r = sc.nextInt();
  
          String bonus = (r >= 9) ? "bonus "sal * 15/ 100 : 
                              (r>=5 && r<9 ) ? "Bonus"+ sal* 10/100 : "no bonus ";

              System.out.println(bonus);
 
      
    }
}