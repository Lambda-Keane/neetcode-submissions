class Solution {
    public int maxProfit(int[] prices) {
        int curMax = 0;
        int max = 0;
        int max2 = 0;
        int lowest = prices[0];
        int curLow = lowest;
        int i = 1;
        while (i < prices.length) {
            lowest = Math.min(lowest, prices[i]);
            max2 = Math.max(max2, prices[i] - lowest);
            if (prices[i] > prices[i-1] && prices[i] > curLow) {
                curMax = Math.max(curMax, prices[i] - curLow); 
            } else {
                max += curMax;
                curMax = 0;
                curLow = prices[i];
            }
            i++;
        }
        if (curMax != 0) max += curMax;
        return max > max2 ? max : max2;
    }
}