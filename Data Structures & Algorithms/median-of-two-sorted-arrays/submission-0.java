class Solution {
   public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int l1 = 0;
        int l2 = 0;
        int median1 = 0;
        int median2 = 0;
        for (int i = 0; i <= (nums1.length+nums2.length)/2; i++) {
            median2 = median1;
            if (l1<nums1.length && (l2>=nums2.length  || nums1[l1] < nums2[l2])) {
                median1=nums1[l1++];
            }
            else {
                median1=nums2[l2++];
            }
        }
        if ((nums1.length + nums2.length)%2==0) {
            return (double) (median2+median1) /2;
        }
        return median1;
    }
}
