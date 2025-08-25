import java.util.Scanner;

public class continueQUESTION {
    public static void main(String args[])  {
        do{
       Scanner sc = new Scanner(System.in); 
        System.out.println("GIVEN NUMBER:");
       int i = sc.nextInt();
       if( i%7 == 0) { continue;}
        System.out.println(i);

       } while(true);
    }
    
}
