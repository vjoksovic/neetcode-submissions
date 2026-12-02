class Solution {
     public static int lengthOfLongestSubstring(String s) {
        if (s.isEmpty())
            return 0;
        int l=0;
        int r=1;
        int res=1;
        HashMap<Character,Integer> map=new HashMap<>();
        map.put(s.charAt(0),0);
        while (r<s.length()) {
            if (!map.containsKey(s.charAt(r)) || map.get(s.charAt(r)) < l) {
                map.put(s.charAt(r),r);
                res = Math.max(res,r-l+1);
                r++;
            } else {
                l = map.get(s.charAt(r))+1;
            }
        }
        return res;
    }
}
