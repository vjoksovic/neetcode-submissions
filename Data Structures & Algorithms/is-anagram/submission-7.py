class Solution:
    def makeMap(self, s):
        m = {}
        for ch in s:
            if ch in m:
                m[ch]+=1
            else:
                m[ch]=1
        return m

    def isAnagram(self, s: str, t: str) -> bool:
        m1=self.makeMap(s)
        m2=self.makeMap(t)
        return m1==m2

        