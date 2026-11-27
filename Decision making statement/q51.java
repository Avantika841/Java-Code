

//Question 51: A study has shown that playing a musical instrument helps in increasing one's IQ by 77 points.
// Chef knows he can't beat Einstein in physics, but he wants to try to beat him in an IQ competition.
//You know that Einstein had an IQ of 170, and Chef currently has an IQ of XX.
//Determine if, after learning to play a musical instrument, Chef's IQ will become strictly greater than Einstein's.
// Print "Yes" if it is possible for Chef to beat Einstein, else print "No" (without quotes).
//You may print each character of the string in either uppercase or lowercase (for example, the strings yEs, yes, Yes, and YES will all be treated as identical).
//Input Format
//• The first and only line of input will contain a single integer XX, the current IQ of Chef.
//Output Format
//• For each testcase, output in a single line "Yes" or "No"
//• You may print each character of the string in either uppercase or lowercase (for example, the strings yEs, yes, Yes, and YES will all be treated as identical).
//Constraints 100<=X<=169

import java.util.Scanner;

public class q51{
 public static void main( String args[]){

  
  Scanner sc = new Scanner (System.in);
 
  System.out.println("  enter the current IQ of Chef :");

  int iqc = sc.nextInt();
  int finalVal = iqc + 77;

  if (finalVal >=177)
  {
   System.out.println("YES");
 }
 else 
 {
   System.out.println("NO");
 }
}
}