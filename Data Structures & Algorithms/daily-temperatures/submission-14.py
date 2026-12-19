class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        #monotonic decresing stack
        stack=[]
        result=[0 for i in range(len(temperatures))]
        for i, h in enumerate(temperatures):
                while stack and h>stack[-1][1]:
                    k = stack.pop()
                    result[k[0]]=i-k[0]
                stack.append([i, h])
        return result