class Solution:
    def makeMap(self, s):
        m=[0]*26
        for ch in s:
            m[ord(ch)-ord("a")]+=1
        return tuple(m)

    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
         m={}
         r=[]
         for string in strs:
            n=self.makeMap(string)
            if n in m:
                m[n].append(string)
            else:
                m[n]=[string]
         for k, v in m.items():
            r.append(v)
         return r

if __name__ == '__main__':
    print(Solution().groupAnagrams(["eat","tea","tan","ate","nat","bat"]))