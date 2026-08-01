class Solution {
    public int missingNumber(int[] nums) {
        int flag = 0;
        int ans = nums.length;

        for (int i = 0; i < nums.length; i++) {
            flag=0;
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == i) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                ans = i;
                break;
            }
        }
        return ans;
    }
}
