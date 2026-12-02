class Solution {
    public static int findMin(int[] nums) {
        if (nums.length == 1)
            return nums[0];
        int l = 0;
        int r = nums.length-1;
        while (l < r) {
            int mid = (l+r)/2;
            if (nums[mid]<nums[r])
                r=mid;
            else
                l=mid+1;
        }
        return nums[l];
    }
}
