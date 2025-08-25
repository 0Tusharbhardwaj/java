package pattern.ARRAYS;

import java.util.*;

public class largestARRAY {
    public static int GETlargest(int numbers[]) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (largest < numbers[i]) {
                largest = numbers[i];
            }

        }
        return largest;
    }

    public static void main(String args[]) {
        int numbers[] = { 11,66898658  , 22, 65, 6, 65564, 657, 5225, 8, 62, 7422352, 4, 698854, 1024, 85, 574, 2, 185, 4, 201, 5,
                42, 15, 7, 3202, 6, 8523, 012, 6, 523, 2, 68, 563, };
        int largest = GETlargest(numbers);
        System.out.println("LARGEST VALUE IS " + largest);
    }


}
