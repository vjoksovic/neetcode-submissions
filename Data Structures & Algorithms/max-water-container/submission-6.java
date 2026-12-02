class Solution {
     public static int maxArea(int[] heights) {
        int area = 0;
        int a = 0;
        int b = heights.length - 1;
        while (a < b) {
            int length = b-a;
            int height = Math.min(heights[a], heights[b]);
            area = Math.max(area, length*height);
            if (heights[a] < heights[b])
                a++;
            else 
                b--;
        }
        return area;
    }
}
