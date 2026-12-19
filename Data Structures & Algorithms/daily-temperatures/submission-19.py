class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        #monotonic decresing stack
        stack=[]
        result=[0 for i in range(len(temperatures))]
        for i in range(len(temperatures)):
                while stack and temperatures[i]>temperatures[stack[-1]]:
                    k = stack.pop()
                    result[k]=i-k
                stack.append(i)
        return result