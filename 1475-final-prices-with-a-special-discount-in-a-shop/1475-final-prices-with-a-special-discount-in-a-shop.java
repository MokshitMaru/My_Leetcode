class Solution {
    public int[] finalPrices(int[] prices) {


        int index;

        for(int i=0;i<prices.length;i++){
            int item=prices[i];
            index=-1;

            for(int j=i+1;j<prices.length;j++){
                if(prices[j]<=prices[i]){
                    index=j;
                    break;

                }
            }
            if(index!=-1){
                prices[i]=item-prices[index];
            }
        }
        return prices;
    }
}