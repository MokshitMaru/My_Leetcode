class Solution {
    public int[] countOppositeParity(int[] nums) {
        int[] answer=new int[nums.length];

        int numE=0;

        for(int i=0;i<nums.length;i++){
            int count=0;

            if(nums[i]%2==0){
                numE=1;
            }
            else{
                numE=0;
            }


            for(int j=i+1;j<nums.length;j++){

                if(numE==1){
                    if(nums[j]%2!=0){
                        count++;

                    }
                }
                else{
                    if(nums[j]%2==0){
                        count++;
                    }
                }
                

            }

            answer[i]=count;
        }

        return answer;
    }
}