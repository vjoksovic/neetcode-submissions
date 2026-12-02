class Solution {
      public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = 0;
        int[] result = new int[2];
        while (i < numbers.length && j < numbers.length) {
            j++;
            if (numbers[i] + numbers[j] == target) {
                result[0] = i+1;
                result[1] = j+1;
                return result;
            }
            if (j+1==numbers.length) {
                i++;
                j=i;
            }
        }
        return result;
    }
}
