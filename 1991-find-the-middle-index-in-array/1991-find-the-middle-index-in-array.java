class Solution {
    public int findMiddleIndex(int[] nums) {


        for(int i=0;i<nums.length;i++){

            int sumL=0;
            int sumR=0;

            for(int j=0;j<i;j++){
                sumL+=nums[j];
            }

            for(int k=i+1;k<nums.length;k++){
                sumR+=nums[k];
            }

            if(sumR==sumL){
                return i;
            }

        }
        
        return -1;
    }
}