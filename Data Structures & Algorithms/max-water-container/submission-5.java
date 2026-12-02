class Solution {
     public static int maxArea(int[] heights) {
        int area = 0;
        int length = 1;
        int a = 0;
        int b = heights.length - 1;
        while (b != a) {
            length = Math.max(length, b-a);
            int height = Math.min(heights[a], heights[b]);
            area = Math.max(area, (b-a)*height);
            if (heights[a] < heights[a+1])
                a++;
            else {
                b--;
                int aa = a;
                while (aa<b) {
                    aa++;
                    if (heights[aa] > heights[a])
                        a=aa;
                }
            }
        }
        return area;
    }
}
