class Solution:

    #change to n#, formula for number

    def encode(self, strs: List[str]) -> str:
        string=""
        for s in strs:
            string+=(str(len(s))+"#"+s)
        return string

    def decode(self, s: str) -> List[str]:
        i=0
        j=1
        l=0
        res=[]
        while j<len(s):
            l=l*10+int(s[i])
            if s[j]=="#":
                string=""
                i=j+1
                for k in range(l):
                    string+=s[i]
                    i+=1
                j=i+1
                res.append(string)
                l=0
            else:
                i+=1
                j+=1
        return res
                


