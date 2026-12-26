class Solution:

    def findMin(self, nums: List[int]) -> int:
        l=0
        r=len(nums)-1
        res=nums[l]
        index=l
        while l<=r:
            m=l+((r-l)//2)
            if nums[m]<res:
                res=nums[m]
                index=m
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
        return index

    def bSearch(self, nums: List[int], target: int, l, r) -> int:
        while l<=r:
            m=l+((r-l)//2)
            if nums[m]>target:
                r=m-1
            elif nums[m]<target:
                l=m+1
            else:
                return m
        return -1
            
        
    def search(self, nums: List[int], target: int) -> int:
        m=self.findMin(nums)
        if nums[m]==target:
            return m
        elif target>nums[m] and target<=nums[-1]:
            return self.bSearch(nums, target, m+1, len(nums)-1)
        else:
            return self.bSearch(nums, target, 0, m)
        return -1