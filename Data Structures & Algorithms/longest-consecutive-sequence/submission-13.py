class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        s = set(nums)
        longest = 0
        for i in nums:
            current = 1
            if i+1 in s:
                continue
            while True:
                if i-1 in s:
                    current+=1
                    i-=1
                else:
                    if current>longest:
                        longest=current
                    break
        return longest
