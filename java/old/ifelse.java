////import java.util.*;
////public class ifelse {
////    public static void main(String args[]){
////        Scanner sc = new Scanner(System.in);
////           int marks = sc.nextInt();
////             if( marks >= 33 ) { System.out.println("passed");}
////                else { System.out.println("failed");}
////    }
////}
// //LARGER FROM TWO NUMBERS
//import java.util.*;
////public class ifelse {
////    public static void main(String args[]){
////        Scanner sc = new Scanner(System.in);
////        int A = sc.nextInt();
////        int B = sc.nextInt();
////        if( A>B ) { System.out.println("A:GOD");}
////        else { System.out.println("B:STILL FAILURE");}
////    }
////}
//
//
//
//// NUMBER IS EVEN OR ODD
//
//
//import java.util.*;
//public class ifelse {
//    public static void main(String args[]){
//        Scanner sc = new Scanner(System.in);
//        int A = sc.nextInt();
//        if( A%2 == 0 ) { System.out.println("NUMBER IS EVEN ");}
//        else { System.out.println("NUMBER IS ODD");}
//    }
//}



// LARGER FROM THREE NUMBERS
import java.util.*;
public class ifelse {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
            if( (A>=B) && ( A>= C ) ) {
                System.out.println("A:GOD");}
            else if( (B>= A) && ( B>= C ) ) {
                System.out.println("B:still failure"); }
            else {
                System.out.println("C:dissapointment");}


    }
}