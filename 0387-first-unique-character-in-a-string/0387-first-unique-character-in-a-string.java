class Solution {
    public int firstUniqChar(String s) {
        
        for(int i = 0 ; i<s.length(); i++){
            char ch = s.charAt(i);
            String sub = s.substring(0,i);
            sub += s.substring(i+1,s.length());
            if(sub.indexOf(ch) != -1){
                continue;
            }
            return i;
        }
        return -1;
    }
}