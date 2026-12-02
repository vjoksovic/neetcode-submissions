class Solution {
     public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<HashMap<Character, Integer>, ArrayList<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            HashMap<Character, Integer> one = new HashMap<>();
            for (char c : chars) {
                if (!one.containsKey(c)) {
                    one.put(c, 1);
                }
                else {
                    one.put(c, one.get(c) + 1);
                }
            }
            if (map.containsKey(one)) {
                map.get(one).add(str);
            }
            else {
                ArrayList<String> list = new ArrayList<>();
                list.add(str);
                map.put(one, list);
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for (Map.Entry<HashMap<Character, Integer>, ArrayList<String>> entry : map.entrySet()) {
            ans.add(new ArrayList<>(entry.getValue()));
        }
        return ans;
    }
}
