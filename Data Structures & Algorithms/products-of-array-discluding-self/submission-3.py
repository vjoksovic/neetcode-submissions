class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        r = [1 for i in range(len(nums))]
        current = 1
        for i in range(len(nums)):
            r[i]=current
            current*=nums[i]
        current=1
        for i in range(len(nums)-1, -1, -1):
            r[i]*=current
            current*=nums[i]
        return r
            

        