class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        i = 0
        s = set()
        res = []
        
        while i < len(nums) - 2:
            if nums[i] not in s:
                s.add(nums[i])
                k = i + 1
                j = len(nums) - 1
                goal = -nums[i]
                
                while k < j:
                    if nums[k] + nums[j] > goal:
                        j -= 1
                    elif nums[k] + nums[j] < goal:
                        k += 1
                    else:
                        res.append([nums[i], nums[k], nums[j]])
                        k += 1
                        j -= 1
                        while k < j and nums[k] == nums[k - 1]:
                            k += 1
            i += 1
            
        return res