class Solution {
    public int reverse(int x) {
        int a=x;
        int ans=0,ans1=0;
        int y=Math.abs(x);
        if(x>0){
            while(x>0){
                int b=x%10;
                 if (ans > Integer.MAX_VALUE / 10 || (ans == Integer.MAX_VALUE / 10 && b > 7)) {
                    return 0;
                }
                ans=ans*10+b;
                x=x/10;
            }
        }
        else{
            while(y>0){
            
                int c=y%10;
                 if (ans1 > Integer.MAX_VALUE / 10 || (ans1 == Integer.MAX_VALUE / 10 && c > 7)) {
                    return 0;
                }
                ans1=ans1*10+c;
                y=y/10;
                
            }
            ans=-ans1;
        }
        return ans;
        
    }
}