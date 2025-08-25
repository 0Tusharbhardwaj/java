package pattern.ARRAYS;

public class linearSEARCH {
    public static int linearsearch(int numbers[] , int key) {
        for(int i = 0 ; i < numbers.length ; i++) {
            if( numbers[i] == key ) {return i ;}
         
        }
        return -1;
    }
    public static void main(String args[]) {
        int numbers[] = {1,2,3,4,5,6,7,8,9,10} ;
        int key = 1;
        int index = linearsearch(numbers, key);
        if (index == -1 ) {
            System.out.println("NOT FOUND");
        }
        else{System.out.println("KEY FOUND ON " + index );}
    }
    
}
