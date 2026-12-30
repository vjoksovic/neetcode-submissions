class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        if len(s)==1:
            return 1 
        if len(s)==0:
            return 0     
        t=set()
        i=0
        t.add(s[i])
        j=1
        res=0
        while j<len(s):
            while s[j] in t:
                t.remove(s[i])
                i+=1
            t.add(s[j])
            res = max(res, j-i+1)
            j+=1
        return res