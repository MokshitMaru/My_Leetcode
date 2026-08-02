class Solution {
    public int[] nextGreaterElements(int[] nums) {


        int answer[]=new int[nums.length];

        int max=nums[0];


        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }

        for(int i=0;i<nums.length;i++){

            if(nums[i]==max){
                    answer[i]=-1;
                    continue;
            }
            for(int j=i+1;j<=nums.length;j++){

                if(j==nums.length){
                    j=0;
                }
              
                if(nums[j]>nums[i]){
                    answer[i]=nums[j];
                    break;
                }
            }
        }

        return answer;
        
    }
}