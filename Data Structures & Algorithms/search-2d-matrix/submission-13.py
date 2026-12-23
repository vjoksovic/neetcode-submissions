class Solution:

    def binarySearch(self, arr, t):
        l=0
        r=len(arr)-1
        while l<=r:
            m=l+((r-l)//2)
            if arr[m]>t:
                r=m-1
            elif arr[m]<t:
                l=m+1
            else:
                return arr[m]
        return -1

    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        l=0
        r=len(matrix)-1
        if target<matrix[l][-1]:
            return -1!=self.binarySearch(matrix[l], target)
        while l<=r:
            m=l+((r-l)//2)
            if matrix[m][-1]>target and matrix[m][0]>target:
                r=m-1
            elif matrix[m][-1]<target and matrix[m][0]<target:
                l=m+1
            else:
                return -1!=self.binarySearch(matrix[m], target)
        return False

            

        