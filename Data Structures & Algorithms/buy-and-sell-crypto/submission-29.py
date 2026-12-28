class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        i=0
        j=1
        res=0
        while j<len(prices):
            res=max(prices[j]-prices[i], res)
            if prices[i]>prices[j]:
                i=j
                j=i+1
            else:
                j+=1
        return res
        