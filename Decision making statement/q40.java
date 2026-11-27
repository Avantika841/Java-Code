

//Question 40: Calculate commission based on sales amount:
//Input: Sales amount
// Logic: Sales < 5000 ? 2% commission 
// Sales 5000–10000 ? 5% commission
//Sales > 10000 ? 10% commission
// Output: Display commission amount.

 import java.util.Scanner;

public class q40{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Sales Amount:");
        double s = sc.nextDouble();

        if ( s < 5000){
         double c = s * 2/100;
        System.out.println("Commission is: " + c);
        }
       else   if ( s >= 5000 && s <10000){
         double c = s * 5/100;
        System.out.println("Commission is: " + c);
        }
         else if ( s >=10000){
         double c = s * 10/100;
        System.out.println("Commission is: " + c);
        }

    }
}