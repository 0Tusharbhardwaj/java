package functions;
import java.util.*;
public class Factorial{
    public static double factorial(int n ) {
        int f = 1;
        for ( int i = 1 ;  i <= n ; i++ )   {
            f = f * i ;
        }
        return f ;
    }
    public static void main(String args []) {
       Scanner sc = new Scanner(System.in);
      int n = sc.nextInt(); 
      int r = sc.nextInt();
       double factn = factorial(n);        //BASIC BINOMIAL COFFICIENT 
       double factr = factorial(r);
      int nmr = n - r ;
       double factnmr = factorial(nmr);
      
      double b1 = factn/factr ;
      double BINOMIALCOFFICIENT = b1/factnmr;
      System.out.println(BINOMIALCOFFICIENT);
       

      
    }
}
