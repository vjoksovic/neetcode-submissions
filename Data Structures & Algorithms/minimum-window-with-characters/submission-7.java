class Solution {
      public static String minWindow(String s, String t) {
        if (t.length() > s.length())
            return "";
        if (t.length() == s.length()) {
            if (s.equals(t))
                return t;
        }
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i), 0) + 1);
            map2.put(t.charAt(i), map2.getOrDefault(t.charAt(i), 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            if (!map1.containsKey(t.charAt(i))) {
                map1.put(t.charAt(i), 0);
            }
        }
        int l=0;
        int resL = 0;
        int resR = s.length()-1;
        boolean found = mapCheck(map1, map2);
        for (int r = t.length(); r < s.length(); r++) {
            map1.put(s.charAt(r), map1.getOrDefault(s.charAt(r), 0) + 1);
            while (mapCheck(map1, map2)) {
                found = true;
                if (r - l < resR - resL) {
                    resL = l;
                    resR = r;
                }
                char leftChar = s.charAt(l);
                map1.put(leftChar, map1.get(leftChar) - 1);
                l++;
            }
        }
        resL--;
        if (!found)
            return "";
        while (!t.contains(s.charAt(resR) + ""))
            resR--;
        return s.substring(resL+1, resR+1);
    }

    private static boolean mapCheck(HashMap<Character, Integer> map1, HashMap<Character, Integer> map2) {
        for (Map.Entry<Character, Integer> entry : map2.entrySet()) {
            if (entry.getValue() > map1.get(entry.getKey()))
                return false;
        }
        return true;
    }
}
