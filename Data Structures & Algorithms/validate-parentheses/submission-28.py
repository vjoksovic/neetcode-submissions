class Solution:
    def isValid(self, s: str) -> bool:
        stack=[]
        m={ ")" : "(", "]" : "[", "}" : "{" }
        for i in s:
            if i in m:
                if stack and m[i]==stack[-1]:
                    stack.pop()
                else:
                    return False
            else:
                stack.append(i)
        return stack==[]
