class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] buckets = new List[nums.length+1];
        HashMap<Integer, Integer> map = new HashMap<>();
         for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            buckets[entry.getValue()].add(entry.getKey());
        }
        int[] result = new int[k];
        int index = 0;
        for (int i = buckets.length-1; i > 0; i--) {
            for (int n : buckets[i]) {
                result[index] = n;
                index++;
                if (index == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
