package ARRAY;

public class pairs {
    public static void pairing(int numbers[]) {
        for(int i = 0 ; i <numbers.length ; i ++) {
            for ( int j = i +1 ; j <numbers.length ; j++) {
                System.out.print("(" + numbers[i] + "," + numbers[j] +")" );
            }
            System.err.println();
        }
    }
    public static void main(String args[]) {
        int numbers[] = {1,5,42,85,64};
         pairing(numbers);
    }

}
