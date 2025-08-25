package functions;
import java.util.*;
public class PrimeINrange {
    public static boolean isPrime(int n) {
        for(int i = 2 ; i <= Math.sqrt(n) ; i ++ ) {
         if( n % i == 0 ) { return false;}
        } 
          return true;
 
     }
    
     public static void PRIMEinRANGE(int x) {
        for(int i = 2 ; i <= x ; i++  ) {
            if (isPrime(i) == true) { System.out.print(i + " ");} 
        }
     }
     public static void main(String args []) {
      Scanner sc = new Scanner(System.in);
      int f = sc.nextInt();
        PRIMEinRANGE(f);

     }
    
}
