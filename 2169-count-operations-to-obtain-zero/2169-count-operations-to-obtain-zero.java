class Solution {
    public int countOperations(int num1, int num2) {

        int result=-1;
        int count=0;
        
        if(num1==0 || num2==0){
            return 0;
        }

        while(result != 0){
            if(num1>=num2){
                num1=num1-num2;
                result=num1;
            }
            else{
                num2=num2-num1;
                result=num2;
            }
            count++;
        }
        return count;

    }
}