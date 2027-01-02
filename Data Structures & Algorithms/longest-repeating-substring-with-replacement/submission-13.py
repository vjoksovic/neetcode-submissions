class Solution:
       def characterReplacement(self, s: str, k: int) -> int:
        t=set()
        for i in s:
            t.add(i)
        res=0
        for i in t:
            l=0
            p=k
            for r in range(len(s)):
                    if s[r]!=i:
                        p-=1 
                    while p < 0:
                        if s[l] != i:
                            p += 1
                        l += 1
                    res=max(res, r-l+1)
        return res


                    
                
        