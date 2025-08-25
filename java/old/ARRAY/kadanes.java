package ARRAY;

public class kadanes {
    public static void KADANEsum(int numbers[] ) {
        int ms = Integer.MIN_VALUE;
        int cs = 0 ;
        for (int i = 0 ; i < numbers.length ; i ++) {
            cs = cs + numbers[i] ;
            if (cs < 0)  {
                cs = 0 ;
            }
            ms= Math.max(ms,cs) ;
        
        }
        System.out.println("MAXIMUM SUM BY KADANE METHOD IS =" + ms);
    }
    public static void main(String args[] ) {
        int numbers[] = { -1,-2,0,2,6,8,9,5} ;
        KADANEsum(numbers);
      }
    
}
