class Solution {
    public int removeDuplicates(int[] nums) {
        int k=0;
        int p=0;
        int i=0;

        for(i=0;i<nums.length;i++){
            if(nums[p]!=nums[i]){
                nums[k]=nums[i-1];
                p=i;
                k++;
            }
            
            
        }
        nums[k]=nums[i-1];
        k++;
        return k;

        
    }
}