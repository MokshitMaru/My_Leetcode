import java.lang.Math;


class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {

        int[] answer=new int[2];

        answer[0]=-1;
        answer[1]=-1;


        int flag=0;

        for(int i=0;i<nums.length;i++){
            flag=0;

            int temp=nums[i];

            for(int j=0;j<nums.length;j++){
                if(Math.abs(i-j)>=indexDifference && Math.abs(nums[i]-nums[j])>=valueDifference){
                    flag=1;
                    answer[0]=i;
                    answer[1]=j;
                    break;

                }
            } 
            if(flag==1){
                break;
            }
        }
    

        return answer;   
    }
}