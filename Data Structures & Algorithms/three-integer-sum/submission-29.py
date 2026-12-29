class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        i = 0
        s = set()
        res = []
        
        while i<len(nums)-2:
            if nums[i] in s:
                i+=1
            else:
                j=i+1
                k=len(nums)-1
                while j<k:
                    t = nums[i]+nums[j]+nums[k]
                    if t==0:
                        res.append([nums[i], nums[j], nums[k]])
                        while j<k and nums[j] == nums[j+1]:
                            j+=1
                        j+=1
                        k-=1
                    elif t>0:
                        k-=1
                    else:
                        j+=1
                s.add(nums[i])
                i+=1

            
        return res