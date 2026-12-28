class Solution {
    public int maxProfit(int[] prices) {
        int largest=0;
        int smallest=prices[0];
        for(int i=0;i<prices.length;i++){
            if(prices[i]<smallest){
                smallest=prices[i];
               
            }
            if(largest<prices[i]-smallest){
                largest=prices[i]-smallest;
            }
        }
        return largest;
    }
}