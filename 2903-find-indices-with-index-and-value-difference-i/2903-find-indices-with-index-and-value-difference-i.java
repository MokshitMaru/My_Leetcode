import java.lang.Math;


class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {


        ArrayList<Integer> list = new ArrayList<>();

        int flag=0;

        for(int i=0;i<nums.length;i++){
            flag=0;

            int temp=nums[i];

            for(int j=0;j<nums.length;j++){
                if(Math.abs(i-j)>=indexDifference && Math.abs(nums[i]-nums[j])>=valueDifference){
                    flag=1;
                    list.add(i);
                    list.add(j);
                    break;

                }
            }
            if(flag==1){
                break;
            }
        }

        if(flag==0){
            list.add(-1);
            list.add(-1);
        }
        int[] answer=new int[list.size()];

        for(int i=0;i<answer.length;i++){
            answer[i]=list.get(i);
        }

        return answer;
    }
}