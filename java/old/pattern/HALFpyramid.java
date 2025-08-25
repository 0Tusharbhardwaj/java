package pattern;

public class HALFpyramid {
    public static void main (String args []) {
        for ( int line = 1 ; line <= 65 ; line ++ ) { 
            for ( int number = 1 ; number <= line ; number ++ ) {
                System.out.print(number);
            }
            System.out.println();
        }
    }
    
}
