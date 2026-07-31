class Solution {
    public boolean isArraySpecial(int[] nums) {

        if(nums.length==1){
            return true;
        }

        int flag=-1;

        for(int i=0;i<nums.length-1;i++){
            int temp1=nums[i];
            int temp2=nums[i+1];
            flag=0;

            if((temp1%2==0 && temp2%2==0) || (temp1%2!=0 && temp2%2!=0)){
                return false;
            }
            else{
                flag=1;
            }
        }
        if(flag==1){
            return true;
        }

        return false;
        
    }
}