class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }

        int b=x;
        int reverse=0;

        while(x>0){
            int a=x%10;
            reverse=reverse*10+a;
            x=x/10;
        }

        if(b==reverse){
            return true;
        }

        return false;
        
    }
}