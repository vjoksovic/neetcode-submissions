class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            char[] one = new char[26];
            for (char c : chars) {
                one[c - 'a']++;
            }
            if (map.containsKey(Arrays.toString(one))) {
                map.get(Arrays.toString(one)).add(str);
            }
            else {
                ArrayList<String> list = new ArrayList<>();
                list.add(str);
                map.put(Arrays.toString(one), list);
            }
        }
        return new ArrayList<>(map.values());
    }
}
