package pattern;

public class hollowRECTANGLE {
    public static void hollowRECT(int ROWS , int COL) {
          for ( int i =1 ; i <= ROWS ;i++ ) {
            for ( int j = 1 ; j <= COL ; j ++) {
                if (i == 1 || i == ROWS || j == 1 || j == COL) { System.out.print("*");
                    
                }
                else {System.out.print(" ");}
            }
            System.out.println();
          } 
    

          }
          public static void main(String args[]) {
            hollowRECT(5, 10);
          }

    }

    

