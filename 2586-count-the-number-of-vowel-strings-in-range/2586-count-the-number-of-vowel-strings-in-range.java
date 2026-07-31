class Solution {
    public int vowelStrings(String[] words, int left, int right) {

        int count=0;


        for(int i=left;i<=right;i++){
            String temp=words[i];

            if((temp.charAt(0)=='a' || temp.charAt(0)=='e' || temp.charAt(0)=='i' || temp.charAt(0)=='o' || temp.charAt(0)=='u') && (temp.charAt(temp.length()-1)=='a' || temp.charAt(temp.length()-1)=='e' || temp.charAt(temp.length()-1)=='i' || temp.charAt(temp.length()-1)=='o' || temp.charAt(temp.length()-1)=='u') ){
                count++;
            }
        }   
        return count;
    }
}