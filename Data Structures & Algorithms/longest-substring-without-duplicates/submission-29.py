class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        t=set()
        i=0
        res=0
        if len(s)==1:
            return 1
        for j in range(len(s)):
            while s[j] in t:
                t.remove(s[i])
                i+=1
            t.add(s[j])
            res=max(j-i+1, res)
        return res