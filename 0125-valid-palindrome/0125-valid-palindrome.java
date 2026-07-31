class Solution {
    public boolean isPalindrome(String s) {

        if(s.equals(" ")){
            return true;
        }

        String temp="";

        for(int i=0;i<s.length();i++){

            char d=s.charAt(i);

            if((d>='a' && d<='z') || (d>='A' && d<='Z') || (d>='0' && d<='9')){
                temp=temp+d;
            }
        }
        temp=temp.toLowerCase();

        if(temp.length()==0 || temp.length()==1){
            return true;
        }
        

        for(int i=0;i<temp.length()/2;i++){
            if(temp.charAt(i)==temp.charAt(temp.length()-i-1)){
                continue;
            }
            else{
            
                return false;
            }
        }
       
        return true;




        
    }
}