class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buyIndex = 0;
        for(int i=1;i<prices.length;i++) {
            int profit = prices[i]-prices[buyIndex];
            if (profit>maxProfit) {
                maxProfit = profit;
            }
            if (profit<0) {
                buyIndex = i;
            }
        }
        return maxProfit;
    }
}
