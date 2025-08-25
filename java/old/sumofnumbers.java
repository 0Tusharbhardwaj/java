import java.util.*;
public class sumofnumbers {
    public static void main(String agrs []) {
        Scanner sc = new Scanner(System.in);
           int n = sc.nextInt();
           int sum = 0 ;
           int i = 1;
             while( i<= n ) {
                 sum = sum + i ; i++;
             }
             System.out.print(sum);
    }
}
