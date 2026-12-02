class Solution {
    public static int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int[] res  = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int current = temperatures[i];
            int streak = 0;
            int oldI = i;
            while (!stack.isEmpty() && current > stack.peek()) {
                streak++;
                if (res[i-1]==0) {
                    res[i-1] = streak;
                    stack.pop();
                }
                i--;
            }
            stack.push(current);
            i = oldI;
        }
        return res;
    }
}
