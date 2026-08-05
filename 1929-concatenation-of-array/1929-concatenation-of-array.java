class Solution {
    public int[] getConcatenation(int[] nums) {

        int[] Ans=new int[2*nums.length];

        for(int i=0;i<nums.length;i++){
            Ans[i]=nums[i];

        }
        for(int i=nums.length;i<2*nums.length;i++){
            Ans[i]=nums[i-nums.length];

        }
        return Ans;
        
    }
}