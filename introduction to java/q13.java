import java.util.*;
public class q13{
 public  static void main(String x[])
{  
  double p =2000;
  double r =10, t=2;
 double CI = p* (Math.pow((1+r/100),t))-p;
 System.out.println("Compound Interest:" +CI);
  }
}