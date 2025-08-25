import java.util.*;
public class breakQUESTION {
    public static void main(String args []){
      do{
       Scanner sc = new Scanner(System.in); 
        System.out.println("GIVEN NUMBER:");
       int i = sc.nextInt();
       if( i%7 == 0) { break;}
        System.out.println(i);

       } while(true);
      }
}
