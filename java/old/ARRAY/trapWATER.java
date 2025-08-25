package ARRAY;

public class trapWATER {
    public static int trappwater(int height[]) {
        int n = height.length;
        //FOR LEFT MAX BOUNDARY 
        int leftmax[] = new int[n] ;
        leftmax[0] = height[0];
        for(int i = 1 ; i <n ; i ++) {
            leftmax[i] = Math.max(height[i] , leftmax[i-1]);

        } 
        // FOR RIGHT MAX BOUNDARY
        int rightmax[] = new int[n] ;
        rightmax[n-1] = height[n-1] ;
        for(int i = n-2 ; i >= 0 ; i--) {
           rightmax[i] = Math.max(height[i] , rightmax[i+1]);
        }
        int trappwater= 0 ;
        for(int i = 0; i < n ; i ++ ) {
            int waterlevel = Math.min(leftmax[i] , rightmax[i]);
            trappwater += waterlevel - height[i] ;
                }
                return trappwater;
    }
    public static void main(String args[]){
        int height[] = { 1,5,8,9,10,1,0,18,10,17};
        trappwater(height);
        System.out.println(trappwater(height));
    }
    
}
