class Solution {
    public boolean isGood(int[] nums) {

        int max=nums[0];


        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }

        if(nums.length!=max+1){
            return false;
        }

        if(nums.length==2){
            if(nums[0]==1 && nums[1]==1){
                return true;
            }
            else{
                return false;
            }
        }

        Arrays.sort(nums);


        int a=1;

        for(int i=0;i<nums.length;i++){

            if(nums[i]==nums.length-1){
                if(nums[i]==nums[i+1]){
                    return true;
                }
                else{
                    return false;
                }
            }
            else{

                if(nums[i]==a){
                    a++;
                }
                else{
                    return false;
                }
            }
            
        }

        return false;
        
    }
}