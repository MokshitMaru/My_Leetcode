class Solution {
    public int strStr(String haystack, String needle) {


        for(int i=0;i<=haystack.length()-needle.length();i++){
            int flag=0;
            for(int j=0;j<needle.length();j++){
                if(needle.charAt(j)!=haystack.charAt(i+j)){
                    flag=0;
                    break;
                }
                else{
                    flag=1;
                }
            }
            if(flag==1){
                return i;
            }
        }
        return -1;
    }
}