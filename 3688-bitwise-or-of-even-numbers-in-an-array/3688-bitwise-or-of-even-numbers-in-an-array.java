class Solution {
    public int evenNumberBitwiseORs(int[] nums) {

        int answer=0;


        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                answer=answer | nums[i];
            }
        }
        return answer;
    }
}