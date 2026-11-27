

//Question 43: Mobile plan billing system:
// Input: Minutes used in a month
// Logic:
// Up to 100 mins ? Base ?199
// 101–300 mins ? ?199 + ?1/min for extra
// 301–500 mins ? ?199 + ?1.5/min for extra
// Above 500 mins ? ?199 + ?2/min for extra
// Output: Total monthly bill.

 import java.util.Scanner;

public class q43 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

          int rs = 199;
        System.out.println("Enter Minutes:");
        int min = sc.nextInt();

        if( min<= 100){
        System.out.println("Total Monthly Bill " + rs);
        }
        else  if( min >=101 && min<=300){
        int leftMin = min - 100;
        System.out.println("Total Monthly Bill " + (rs + (leftMin * 1) ));
        }
          else  if( min >=301 && min<=500){
        double leftMin = min - 100;
        System.out.println("Total Monthly Bill " + (rs + (leftMin * 1.5) ));
        }
        else {
        int leftMin = min - 100;
        System.out.println("Total Monthly Bill " + (rs + (leftMin * 2) ));
        }
    }
}