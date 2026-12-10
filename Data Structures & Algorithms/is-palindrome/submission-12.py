class Solution:

    def alphaNum(self, c):
        return (ord('A') <= ord(c) <= ord('Z') or
                ord('a') <= ord(c) <= ord('z') or
                ord('0') <= ord(c) <= ord('9'))

    def isPalindrome(self, s: str) -> bool:
        i=0
        j=len(s)-1
        while i<j:
            while not self.alphaNum(s[i]) and i<j:
                i+=1
            while not self.alphaNum(s[j]) and i<j:
                j-=1
            if s[i].lower()==s[j].lower():
                i+=1
                j-=1
                continue
            else:
                return False
        return True
        

        
        
        