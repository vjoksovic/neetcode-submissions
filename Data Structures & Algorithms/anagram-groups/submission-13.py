class Solution:
    def makeMap(self, s):
        m={}
        for ch in s:
            if ch in m:
                m[ch]+=1
            else:
                m[ch]=1
        return tuple(sorted(m.items()))

    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
         #kljuc mapa vrednost lista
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