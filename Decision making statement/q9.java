
   //Question 9: Write a java program to input any alphabet and check whether it is vowel or consonant.

    import java.util.Scanner;
 
     public class q9{

     public static void main(String args []){
 
     Scanner sc =new Scanner (System.in);

     System.out.println("Enter Any Alphabet :");
       int ch = sc.next().charAt(0);
 
  if ( ( ch =='a' || ch == 'e' || ch == 'i' || ch =='o' || ch == 'u') ||  
       ( ch =='A' || ch == 'E' || ch == 'I' || ch =='O' || ch == 'U'))
  {
  System.out.println(" Vowel ");
  }
 else 
   {
  System.out.println(" Consonant");
  }

}

}