class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        s = {}
        r = []
        for i in range(len(nums)):
            s[nums[i]]=i
        for i in range(len(nums)):
            if (target-nums[i]) in s and s[target-nums[i]]!=i:
                r.append(i)
                r.append(s[target-nums[i]])
                return r
        return r

        