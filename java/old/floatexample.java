import java.util.*;
    public class floatexample {
        public static void main(String arg[]){
            Scanner sc = new Scanner(System.in);
               float pencil = sc.nextFloat();
               float pen = sc.nextFloat();
               float eraser = sc.nextFloat();
                  float cost = pencil + pen + eraser ;
                      System.out.println(cost);
                      double tax = cost * 0.18;
                        System.out.println(tax);
                         double total = cost + tax ;
                              System.out.println(total);

        }
}
