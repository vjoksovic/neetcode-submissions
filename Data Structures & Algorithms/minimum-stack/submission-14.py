class MinStack:

    def __init__(self):
        self.stack = []
        self.m=[]
        

    def push(self, val: int) -> None:
        self.stack.append(val)
        if len(self.m)==0 or val<=self.m[-1]:
            self.m.append(val)
        

    def pop(self) -> None:
        if len(self.stack)>0:
            el=self.stack.pop()
            if self.m[-1]==el:
                self.m.pop()
        
    def top(self) -> int:
        if len(self.stack)>0:
         return self.stack[-1]
        

    def getMin(self) -> int:
        return self.m[-1]
