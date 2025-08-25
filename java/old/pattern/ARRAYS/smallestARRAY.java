package pattern.ARRAYS;

 public class smallestARRAY {
    public static int GETsmallest(int numbers[]) {
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (smallest > numbers[i]) {
                smallest = numbers[i];
            }

        }
        return smallest;
    }

    public static void main(String args[]) {
        int numbers[] = { 98, 52645, 465, 9, 65, 96, 5, 65635, 296, 1, 526, 45, 6, 415, 4, 56, 41, 5, 41, 54, 9, 646,
                15, 41, 45, 6, 5, 62, 641, 632, 4, 965, 416, 45, 65, 9, };
        int smallest = GETsmallest(numbers);
        System.out.println("SMALLEST NUMBER IS " + smallest);

    }

}
