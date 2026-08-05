class Solution {
    public int[] shuffle(int[] nums, int n) {
        

        int[] answer=new int[nums.length];

        int k=0;

        for(int i=0;i<(nums.length)/2;i++){
            answer[k]=nums[i];
            k++;
            answer[k]=nums[n+i];
            k++;
        }

        return answer;
    }
}