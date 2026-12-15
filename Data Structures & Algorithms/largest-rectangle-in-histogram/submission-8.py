class Solution:
     def largestRectangleArea(self, heights: List[int]) -> int:
        stack=[]
        res=0
        for i, h in enumerate(heights):
            if not stack:
                stack.append([i, h])
            else:
                if h>=stack[-1][1]:
                    stack.append([i, h])
                else:
                    start=0
                    while stack and h<stack[-1][1]:
                        j,k=stack.pop()
                        sr=(i-j)*k
                        if sr>res:
                            res=sr
                        start=j
                    stack.append([start, h])
        for l in stack:
            sr=(len(heights)-l[0])*l[1]
            if sr>res:
                res=sr
        return res

        