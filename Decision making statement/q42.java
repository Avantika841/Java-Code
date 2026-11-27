

//Question 42: Employee salary hike based on performance and years of service:
//Input: Basic salary, Years of service, Performance rating (1–5)
// Logic:
//If rating >= 4 and service > 5 yrs ? 20% hike
//Else if rating >= 3 ? 10%
//Else ? 5%

 import java.util.Scanner;

public class q42 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Basic Salary:");
        double sal = sc.nextDouble();

        System.out.println("Enter Years of service:");
        double serv = sc.nextDouble();
     
        System.out.println("Performance rating (1–5):");
        double rat = sc.nextDouble();

        if ( rat >=4 && serv >5 ){
         double totalSalHike= sal * 20 /100;
          double totalSal = sal + totalSalHike;
          System.out.println( "Total Salary After Hike : " + totalSal);
        }
       else  if ( rat >=3&& serv >5 ){
         double totalSalHike = sal * 10 /100;
          double totalSal = sal + totalSalHike;
          System.out.println( "Total Salary After Hike : " + totalSal);
        }
       else {
         double totalSalHike = sal * 5 /100;
          double totalSal = sal + totalSalHike;
          System.out.println( "Total Salary After Hike : " + totalSal);
    }

    }
}