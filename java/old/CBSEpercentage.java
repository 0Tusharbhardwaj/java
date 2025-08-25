import java.util.*;
public class CBSEpercentage {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        int Maths = sc.nextInt();
        int English = sc.nextInt();
        int SST = sc.nextInt();
        int Science = sc.nextInt();
        int Hindi = sc.nextInt();
        int MM = sc.nextInt();
        int Total = ( Maths + English + SST + Science + Hindi);
        int percentage = ( Total * 100 ) / (MM)  ;
             System.out.println( "MARKS OBTAINED " + Total);
             System.out.println( "PERCENTAGE OBTAINED " + percentage);
             if( percentage >= 33 ) { System.out.print(" PASSED ");}
             else { System.out.print( " FAILED ");}
    }
}
