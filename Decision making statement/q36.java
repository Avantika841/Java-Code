

//Question 36: Write a Java program to check whether a person is a Child, Teenager, Adult, or Senior Citizen based on the given age

//Explanation:
//Age < 13: Category = Child
//Age >= 13 and Age <= 19: Category = Teenager
//Age >= 20 and Age <= 59: Category = Adult
//Age 60+: Category = Senior

//Since Age = 16, the person is categorized as Teenager.

import java.util.Scanner;

public class q36 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter Your Age :");
        int age = sc.nextInt();

       if ( age <13 )
     {
        System.out.println("Child");
      } 
       else if ((age >=13 ) && (age<=19))
     {
        System.out.println("Teenager");
      }
      else if ((age >=20 ) && (age<=59))
     {
        System.out.println("Adult");
      }
     else 
     {
        System.out.println("Old");
      }
    }
}