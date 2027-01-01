class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        i=0
        res=0
        for j in range(len(prices)):
            while prices[j]<prices[i]:
                i+=1
            res=max(res, prices[j]-prices[i])
        return res
        