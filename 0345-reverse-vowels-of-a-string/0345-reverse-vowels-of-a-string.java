class Solution {

    static boolean isVowel(char x){
        if(x=='a'||x=='e'||x=='i'||x=='o'||x=='u'||x=='A'||x=='E'||x=='I'||x=='O'||x=='U'){
            return true;
        }
        return false;
    }
    public String reverseVowels(String s) {

        int left=0;
        int right=s.length()-1;
        StringBuilder sb=new StringBuilder(s);

        while(left<right){

        

        if(isVowel(sb.charAt(left)) && isVowel(sb.charAt(right))){
            char temp=sb.charAt(left);
            char t=sb.charAt(right);
            sb.setCharAt(left,t);
            sb.setCharAt(right,temp);

            left++;
            right--;

            
        }
        else if(isVowel(sb.charAt(left)) && !(isVowel(sb.charAt(right)))){
            right--;

        }

        else if(!(isVowel(sb.charAt(left))) && isVowel(sb.charAt(right))){
            left++;

        }
        else{
            left++;
            right--;
        }
        }

        s=sb.toString();

        return s;



        
        
    }
}