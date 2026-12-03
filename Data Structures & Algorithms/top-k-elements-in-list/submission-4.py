class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        #bucket sort
        m={}
        r=[[]for i in range(len(nums))]
        res=[]
        for i in nums:
            if i in m:
                m[i]+=1
            else:
                m[i]=1
        for p, v in m.items():
            r[v-1].append(p)
        for i in range(len(r)-1,-1,-1):
            if len(r[i])>0:
                for j in r[i]:
                    res.append(j)
                    k-=1
                    if k==0:
                        return res
        return res

        