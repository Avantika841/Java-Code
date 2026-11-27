

//Question 17: Write a java program to find all factors of a number.

 import java.util.Scanner;

public class q17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();
         
         int i =1;
          System.out.println("Factors of " + n + ":");
      
         while ( n >=i){
         
          if (n % i ==0)
                 {
                  System.out.println(i);
                  }
          
                i++;

        }
    }
}