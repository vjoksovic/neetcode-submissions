class Solution {
 
      public static int longestConsecutive(int[] nums) {
        if (nums.length==0)
            return 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
            else {
                map.put(nums[i], 1);
            }
        }
        if (map.keySet().size()==1)
            return 1;
        int longest = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (!map.containsKey(entry.getKey()-1)) {
              int currentNum = entry.getKey();
              int currentStrak = 1;
              while (map.containsKey(currentNum+1)) {
                  currentNum++;
                  currentStrak++;
              }
              longest = Math.max(longest, currentStrak);
            }
        }
     
        return longest;
    }
}
