import java.util.*;
public class switchstatement {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
//           int number = sc.nextInt();
//              switch(number) {
//            case 1: System.out.println("BURGER");
//                    break;
//            case 2:System.out.println("MOMOS");
//                    break;
//            case 3:System.out.println("SAMOSA");
//                    break;


        // WORKING CALCULATOR
        int A = sc.nextInt();
        int B = sc.nextInt();
        char operator = sc.next().charAt(0);

        switch(operator) {
            case '+' : System.out.println( A+B );
                break;
            case '-' : System.out.println( A-B );
                break;
            case '*' : System.out.println( A*B );
                break;
            case '/' : System.out.println( A/B );
                break;
            case '%' : System.out.println( A%B );
                break;
        }

    }
}
