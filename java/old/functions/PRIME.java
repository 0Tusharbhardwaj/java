package functions;
import java.util.*;
public class PRIME {
    public static boolean isPrime (int n) {
        for (int i =2 ; i<= n-1 ; i ++) {
            if (n%i == 0 ) {
            return false;}
        }
        return true;


    }
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isprime = isPrime(n);
        if ( isprime == true) {
            System.out.println("NUMBER IS PRIME");
        }
        else {System.err.println("NUMBER IS NOT PRIME");}
    }
}
