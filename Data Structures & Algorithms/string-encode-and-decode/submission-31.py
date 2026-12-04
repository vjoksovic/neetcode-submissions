class Solution:

    #change to n#, formula for number

    def encode(self, strs: List[str]) -> str:
        string=""
        for s in strs:
            string+=(str(len(s))+"#"+s)
        return string

    def decode(self, s: str) -> List[str]:
            r=[]
            i=0
            j=1
            length=0
            string=""
            while True: 
                if i==len(s):
                    break
                length=length*10+int(s[i])
                if s[j]=="#":
                    for k in range(length):
                        string+=(s[j+1+k])
                    r.append(string)
                    string=""
                    i=j+length+1
                    j=i+1
                    length=0
                    continue
                i+=1
                j+=1
            return r