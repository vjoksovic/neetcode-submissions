class Solution {
   public static int trap(int[] height) {
        int area = 0;
        int a = 0;
        int b = height.length - 1;
        int height1 = height[a];
        int height2 = height[b];
        while (a < b) {
            if (height1 < height2) {
                a++;
                height1 = Math.max(height1, height[a]);
                area += height1 - height[a];
            }
            else {
                b--;
                height2 = Math.max(height2, height[b]);
                area += height2 - height[b];
            }
        }
        return area;
    }
}
