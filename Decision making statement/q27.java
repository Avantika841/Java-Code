

//Question 27: Write a Java program to input marks of five subjects: Physics, Chemistry, Biology, Mathematics, and Computer. 
//Calculate the percentage and display the grade according to the following rules.

//Grading Rules:
//percentage >= 90: Grade A
//percentage >= 80: Grade B
//percentage >= 70: Grade C
//percentage >= 60: Grade D
//percentage >= 40: Grade E
//percentage < 40: Grade F

  import java.util.Scanner;
 
 public class q27{

 public static void main(String args []){

 Scanner sc =new Scanner (System.in);

 System.out.println("Enter Physics Marks :");
 double p = sc.nextDouble();

 System.out.println("Enter Chemistry Marks :");
 double c = sc.nextDouble();

 System.out.println("Enter Biology Marks :");
 double b = sc.nextDouble();

 System.out.println("Enter Mathematics Marks :");
 double m = sc.nextDouble();
 
  System.out.println("Enter Computer Marks :");
 double r = sc.nextDouble();

 //  double total = p + c + b + m + r ;
  // System.out.println(total);
    //double per = total /5; 

    double per =( p + c + b + m + r)/5 ;

 if (per >=90)
{
 System.out.println ("Grade A ");
}
 else if (per >=80)
{
 System.out.println ("Grade B ");
}
 else if (per >= 70)
{
 System.out.println ("Grade C");
}
  else if (per >= 60)
{
 System.out.println ("Grade D");
}
 else if (per >= 40)
{
 System.out.println ("Grade E");
}
 else
{
 System.out.println (" Grade F");
}
   
}

}