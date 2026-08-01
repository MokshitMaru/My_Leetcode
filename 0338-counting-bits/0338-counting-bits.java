class Solution {
    public int[] countBits(int n) {
        int[] results=new int[n+1];
       
        int count=0;

        for(int i=0;i<=n;i++){
            count=0;
            if(i==0){
                results[i]=0;
                continue;
            }
            int c=i;
            while(c>0){
                
                int a=c%2;
                if(a==1){
                    count++;
                }
                c=c/2;
            }
            results[i]=count;
            
        }

        return results;
    }
}