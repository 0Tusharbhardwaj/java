package pattern.ARRAYS;

public class BINARYsearch {
    public static int binarysearch(int numbers[] , int key) {
        int start = 0;
        int end = numbers.length - 1 ;
        while(start <= end) {
          int mid = (start + end ) / 2 ;
          if(numbers[mid] == key ) {
            return mid;
          }
          if (numbers[mid ] < key ) {
            start = mid + 1;
          }
          else{end = mid - 1 ;}
        
        } 
        return -1 ;
    }
    public static void main(String args[]) {
        int numbers[] = {1,1545,415,452,102,12,145,412,22};
        int key = 22;
        int index = binarysearch(numbers, key);
        System.out.println("INDEX OF GIVEN NUMBER" +"=" + index);
    }
      
}
