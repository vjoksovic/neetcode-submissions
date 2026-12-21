class Solution:
    def trap(self, height: List[int]) -> int:
        stack=[]
        res=0
        for i, h in enumerate(height):
            while stack and h>stack[-1][1]:
                b=stack.pop()
                if not stack:
                    break
                res+=(min(stack[-1][1],h)-b[1]) * (i-stack[-1][0]-1)
            stack.append([i,h])
        return res