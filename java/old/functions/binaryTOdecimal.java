
package functions;
 import java.util.*;
 
public class binaryTOdecimal {
    public static void biTOdec(int biNum) {
         int MYnum = biNum;
        int dec = 0;
        int pow = 0 ;
        while ( biNum  >0 )   {
             int lastDigit = biNum % 10 ;
             dec = dec + lastDigit* (int)Math.pow(2, pow);
             pow++;
             biNum = biNum / 10 ;


    }
    System.out.print("BINARY TO DECIMAL:" + MYnum + "=" + dec );


    
}
  public static void main(String args[]) {
    Scanner sc  = new Scanner(System.in);
    int n = sc.nextInt();
    biTOdec(n);
  }

}