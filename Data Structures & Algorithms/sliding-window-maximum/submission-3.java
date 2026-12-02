class Solution {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Deque<Integer> q = new LinkedList<>();
        int i=0;
        int z=0;
        for (int r = 0; r < nums.length; r++) {
            z++;
            if (q.isEmpty())
                q.add(nums[r]);
            else {
                if (q.getLast() >= nums[r]) 
                    q.addLast(nums[r]);
                else {
                    while (q.getLast() < nums[r]) {
                        q.removeLast();
                        if (q.isEmpty())
                            break;
                    }
                    q.add(nums[r]);
                }
            }
            if (z>=k) {
                res[i++] = q.peek();
                if (q.getFirst() == nums[r-k+1])
                    q.removeFirst();
            }
        }
        return res;
    }
}
