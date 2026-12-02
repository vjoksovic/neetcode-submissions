class Solution {
         public static int largestRectangleArea(int[] heights) {
        int surface = 0;
        Stack<Integer[]> stack = new Stack<>();
        for (int i = 0; i < heights.length; i++) {
            if (stack.empty()) {
                stack.push(new Integer[]{i, heights[i]});
                surface = heights[i];
            }
            else {
                Stack<Integer[]> clone = (Stack<Integer[]>) stack.clone();
                int minHeight = heights[i];
                surface = Math.max(heights[i], surface);
                while (!clone.empty()) {
                    int length = i-clone.peek()[0]+1;
                    int height = clone.peek()[1];
                    if (height < minHeight)
                        minHeight = height;
                    surface = Math.max(minHeight*length, surface);
                    clone.pop();
                }
                stack.push(new Integer[]{i, heights[i]});
            }
        }

        return surface;
    }
}
