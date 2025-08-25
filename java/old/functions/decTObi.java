package functions;
import java.util.*;
public class decTObi {
    public static void decTObi(int n ) {
        int MYNUM = n ;
        int bi = 0;
        int pow = 0 ;
         while (n>0) {
            int rem = n % 2 ;
            bi = bi +rem * (int) Math.pow(10, pow);
            pow++;
            n = n /2;

         }
         System.out.println("DECIMAL TO BINARY " + MYNUM + "=" + bi  ) ;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        decTObi(n);
    }
}
