class Solution {
    public static int largestRectangleArea(int[] heights) {
        int surface = heights[0];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <= heights.length; i++) {
            int curr = (i == heights.length) ? 0 : heights[i];
            while (!stack.isEmpty() && curr < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int length = stack.isEmpty()? i : i - stack.peek() - 1;
                surface = Math.max(height * length, surface);
            }
            stack.push(i);
        }

        return surface;
    }
}
