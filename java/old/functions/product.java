package functions;
import java.util.*;
public class product {
    public static int productof(int a , int b )  { 
        int Product = a * b ;
        return Product;
    }
    public static void main ( String args[] ) {
     Scanner sc = new Scanner(System.in);
     int a = sc.nextInt();
     int b = sc.nextInt();
     int product = productof(a, b);
         System.out.println(product);

    }
    
}
