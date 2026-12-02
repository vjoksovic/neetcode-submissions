class Solution {
    public static int binary_search(int l, int r, int[] nums, int target) {
        if (nums.length == 1) {
            if (nums[0] == target) {
                return 0;
            }
            else
                return -1;
        }
       if (l>r)
           return -1;
       int m = (l+r)/2;
       if (nums[m]==target)
           return m;
       if (target<nums[m]) {
           if (m!=0)
               return binary_search(l, m - 1, nums, target);
           else 
               return -1;
       }
       else {
           if (m != nums.length - 1)
               return binary_search(m + 1, r, nums, target);
           else 
               return -1;
       }
    }

    public static int binary_search2(int l, int r, int[][] nums, int target) {
        if (nums.length==0)
            return -1;
        if (nums.length==1)
            return binary_search(0, nums[0].length-1, nums[0], target);
        if (l>r)
            return -1;
        int m = (l+r)/2;
        if (nums[m][0]<=target && target<=nums[m][nums[m].length-1])
            return binary_search(0, nums[m].length-1, nums[m], target);
        if (target<nums[m][0])
            return binary_search2(l, m-1, nums, target);
        else
            return binary_search2(m+1, r, nums, target);
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        return -1!=binary_search2(0, matrix.length-1, matrix, target);
    }
}
