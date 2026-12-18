class Solution:
    def maxArea(self, heights: List[int]) -> int:
        i=0
        j=len(heights)-1
        res=0
        while i<j:
            s=min(heights[i], heights[j]) * (j-i)
            if s>res:
                res=s
            if heights[i]>heights[j]:
                j-=1
            else:
                i+=1
        return res
        