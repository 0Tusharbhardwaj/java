package pattern;
import java.util.*;
public class numberPRY {
    public static void NUMBERpry(int n ) {
        for(int i = 1 ; i <= n ; i++ ) {
            for(int j = 1
             ; j <= n - i ; j++  ) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        NUMBERpry(n);
    }
}
