class Solution {
    public static int maxProfit(int[] prices) {
        int i=0;
        int j=0;
        int res=0;
        for (int k=0; k<prices.length; k++) {
            if (prices[i]<prices[j]) {
                res=Math.max(res,prices[j]-prices[i]);
            } else
                i=j;
            j++;
        }
        return res;
    }
}
