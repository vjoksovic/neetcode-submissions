class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        pair = [(p, s) for p, s in zip(position, speed)]
        pair.sort(reverse=True)
        fleets=1
        time = (target - pair[0][0]) / pair[0][1]
        for i in range(1, len(pair)):
            p=pair[i]
            n = (target - p[0]) / p[1]
            if n > time:
                fleets+=1
                time = n
        return fleets