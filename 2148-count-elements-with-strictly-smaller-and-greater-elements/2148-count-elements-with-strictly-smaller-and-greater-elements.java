class Solution {

    public int countElements(int[] nums) {
        

        int count=0;

        for(int i=0;i<nums.length;i++){

            int g=0;
            int m=0;


            for(int j=0;j<nums.length;j++){


                if(nums[j]>nums[i]){
                    g=1;
                }

                else if (nums[j]<nums[i]){
                    m=1;
                }
            }

            if(g==1 && m==1){
                count++;
            }
        }




    return count;




    }
    
}