//Write a Java program to convert seconds into hours, minutes, and seconds
 public class q17{
 public static void main(String x[])
{
  int sec= 3665;

  int hr = sec/3600;
  int min = (sec % 3600)/60;
  int second = sec % 60;
  
  System.out.println("Hour:" +hr);
    System.out.println("Minutes:" +min);
    System.out.println("Seconds:" +second);
}
}
