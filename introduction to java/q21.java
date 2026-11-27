        //Write a Java program to reverse a number without using a loop.
    
        public class q21{
           public static void main(String x[]){
            
            int num = 123;
         
           int a=  num % 10 ;
           int b= (num/10) % 10;
           int c = num/100;
         
           int sum = a * 100 + 2 * 10 + c ;
         System.out.println(" Reverse number without using Loop :" +sum);
           }
      }
          
         
