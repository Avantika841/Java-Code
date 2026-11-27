import java.util.Scanner;

public class q20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Number before swapping: " + n);

        int original = n;
        int temp =1;
       
        while ( n >9)
        {
          temp = temp * 10;
          n = n / 10;
        }
       

        int firstDigit = original/temp;
        int middle = original % temp ;
        int lastDigit = middle % 10;

       
     
        int result = lastDigit * temp + middle * 10 + firstDigit;

        System.out.println("Number after swapping: " + result);
    }
}