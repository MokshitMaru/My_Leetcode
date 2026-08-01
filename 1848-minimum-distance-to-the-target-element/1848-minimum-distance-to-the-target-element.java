import java.lang.Math;

class Solution {
    public int getMinDistance(int[] nums, int target, int start) {

        int min=Integer.MAX_VALUE;


        for(int j=0;j<nums.length;j++){

            if(nums[j]==target && Math.abs(j-start)<min){
                min=Math.abs(j-start);
            }


    }
    return min;

}
}