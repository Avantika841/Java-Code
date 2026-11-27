//Write a Java program to input cost price and selling price and determine profit or loss


import java.util.Scanner;

public class q37 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a cost price : ");
        int cp = sc.nextInt();

       System.out.println("Enter a selling price : ");
        int sp = sc.nextInt();

      String result =( cp > sp )? " loss " : ( cp < sp )? "profit " : "no profit no loss " ;

     System.out.println(result);
}
}