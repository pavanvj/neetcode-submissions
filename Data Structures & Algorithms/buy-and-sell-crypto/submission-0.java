class Solution {
    public int maxProfit(int[] prices) {
        int minUntilNow = prices[0], maxProfit = 0;
        for(int i=1;i<prices.length;i++){
           maxProfit = Math.max(prices[i]-minUntilNow,maxProfit);
           minUntilNow = Math.min(minUntilNow,prices[i]);
        }
        return maxProfit;
    }
}
