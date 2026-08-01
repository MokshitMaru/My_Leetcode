import java.util.ArrayList;

class Solution {
    public static int count=0;
    public int hammingWeight(int n) {

        int count=0;
        
        if(n==0){
            return 0;
        }
        while(n !=1){
            int a=n%2;
            if(a==1){
                count++;

            }
            n=n/2;
        }
        return count+1;
        
    }
}