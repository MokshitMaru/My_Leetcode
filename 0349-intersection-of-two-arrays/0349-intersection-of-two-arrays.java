class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int count=0;
        int flag=0;
        int temp[]=new int[2000];
        int a=0;


        for(int i=0;i<nums1.length;i++){
            count=0;
            for(int num:nums2){
                if(nums1[i]==num){
                    count=count+1;
                }
            }
            if(count>=1){
                temp[a]=nums1[i];
                a++;
                flag=1;
            }
            
        }

        for(int i=0;i<a-1;i++){
            for(int j=0;j<a-i-1;j++){
                if(temp[j+1]>temp[j]){
                    int t=temp[j+1];
                    temp[j+1]=temp[j];
                    temp[j]=t;
                }
            }
        }
        
        int c=1;
            for(int i=1;i<a;i++){
                if(temp[i]!=temp[i-1]){
                    c=c+1;
                }
            }
            int Result[]=new int[c];
            if(flag==0){
                return new int[0];
            }
            Result[0]=temp[0];
            int b=1;
            for(int i=1;i<a;i++){
                if(temp[i]!=temp[i-1]){
                   Result[b]=temp[i];
                   b++;
                }
               
            }
            return Result;
        
    }
}