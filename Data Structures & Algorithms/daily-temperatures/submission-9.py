class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        #monotonic decresing stack
        stack=[]
        result=[0 for i in range(len(temperatures))]
        for i, t in enumerate(temperatures):
            while stack and t > stack[-1][1]:
                si, st = stack.pop()
                j = i - si
                result[si] = j
            stack.append((i,t))
        return result

        