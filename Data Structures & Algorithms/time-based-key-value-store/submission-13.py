class TimeMap:

    def __init__(self):
        # mapira key -> lista parova [timestamp, value]
        self.store = {}

    def set(self, key: str, value: str, timestamp: int) -> None:
        if key not in self.store:
            self.store[key] = []
        self.store[key].append([timestamp, value])

    def get(self, key: str, timestamp: int) -> str:
        res = ""
        values = self.store.get(key)
        if values == None:
            values=[]
        
        l, r = 0, len(values) - 1
        while l <= r:
            m = l + ((r - l) // 2)
            if values[m][0] <= timestamp:
                res = values[m][1]
                l = m + 1        
            else:
                r = m - 1    
                
        return res