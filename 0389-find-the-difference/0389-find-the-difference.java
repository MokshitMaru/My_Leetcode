class Solution {
    public char findTheDifference(String s, String t) {

        // for(int i=0;i<t.length();i++){
        //     char d=t.charAt(i);
        //     String sub = s.substring(i, s.length());
        //     if(sub.indexOf(d)!=-1){
        //         continue;
        //     }
        //     return d;
        // }
        // return t.charAt(0);
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i<s.length(); i++){
            char d = s.charAt(i);
            int ascii = (int)d;
            sum1 += ascii;
        }

        for(int i = 0; i<t.length(); i++){
            char d = t.charAt(i);
            int ascii = (int)d;
            sum2 += ascii;
        }

        char ans = (char)(sum2-sum1);
        return ans;
    }
}