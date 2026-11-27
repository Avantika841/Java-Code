

//Question 32: An automobile company manufactures two-wheelers (TW) and four-wheelers (FW).
// The company manager wants to determine how many two-wheelers and four-wheelers should be
// manufactured based on the following data:

//- Total number of vehicles = V
//- Total number of wheels = W

//Find the number of two-wheelers and four-wheelers using the given values.

  import java.util.Scanner;
 
 public class q32{

 public static void main(String args []){

  Scanner sc = new Scanner (System.in);

  System.out.println("Enter Total Number of vehicles : ");
   int v =sc.nextInt();

  System.out.println("Enter Total Number of Wheels : ");
  int w =sc.nextInt();

   int fw = (w - 2 * v) / 2;

    int tw = v - fw;

        System.out.println("Number of Two-Wheelers = " + tw);
        System.out.println("Number of Four-Wheelers = " + fw);
    }
}

  


   


