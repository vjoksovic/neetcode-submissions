class Solution:

    def eat(self, piles, k):
        h = 0
        for p in piles:
            h += (p + k - 1) // k
        return h


    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        l=1
        r=max(piles)
        res=r
        while l<=r:
            m=l+((r-l)//2)
            if self.eat(piles, m)<=h:
                r=m-1
                res=m
            elif self.eat(piles, m)>h:
                l=m+1
        return res