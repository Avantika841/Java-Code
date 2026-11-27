//Write a Java program to toggle the case of an alphabet using ASCII values.

  import java.util.Scanner;
  public class q27{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);

  System.out.println("Enter Character : ");

  char ch = sc.next().charAt(0);

    char  character = (ch >= 'A' &&  ch<= 'Z') ?(char) (ch+32) :(char)( ch-32);
    System.out.println(character);
 }
}
 
 