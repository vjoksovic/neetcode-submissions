class Solution:

    def op(self, num1, num2, op):
        num1=int(num1)
        num2=int(num2)
        if op=='-':
            return num1-num2
        if op=='+':
            return num1+num2
        if op=='*':
            return num1*num2
        if op=='/':
            return num1/num2

    def evalRPN(self, tokens: List[str]) -> int:
        if len(tokens)==0:
            return 0
        if len(tokens)==1:
            return int(tokens[0])
        operations=['-', '+', '/', '*']
        stack = []
        res=0
        for i in tokens:
            if i not in operations:
                stack.append(i)
            else:
                num2 = stack.pop()
                num1 = stack.pop()
                res = self.op(num1, num2, i) 
                stack.append(res)
        return int(res)
