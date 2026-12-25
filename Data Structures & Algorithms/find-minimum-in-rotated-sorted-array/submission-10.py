class Solution:
    def findMin(self, nums: List[int]) -> int:
        l=0
        r=len(nums)-1
        res=nums[l]
        while l<=r:
            m=l+((r-l)//2)
            if nums[m]<res:
                res=nums[m]
            if nums[l]>nums[r]:
                if nums[m]<nums[l]:
                    r=m-1
                else:
                    l=m+1
            else:
                if nums[m]>nums[l]:
                    r=m-1
                else:
                    l=m+1
        return res
        
        