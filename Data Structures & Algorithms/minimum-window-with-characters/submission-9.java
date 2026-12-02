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
        int formed = 0;
        boolean found = false;
        Set<Character> tSet = new HashSet<>();
        for (char c : t.toCharArray()) tSet.add(c);
        for (int r = 0; r < s.length(); r++) {
            if (tSet.contains(s.charAt(r))) {
                boolean correct = (map1.get(s.charAt(r)) >= map2.get(s.charAt(r)));
                map1.put(s.charAt(r), map1.getOrDefault(s.charAt(r), 0) + 1);
                if (!correct && map1.get(s.charAt(r)) == map2.get(s.charAt(r))) {
                    formed++;
                }
            }
            while (formed==map2.size()) {
                found = true;
                if (r - l < resR - resL) {
                    resL = l;
                    resR = r;
                }
                char leftChar = s.charAt(l);
                if (tSet.contains(leftChar)) {
                    if (map1.get(leftChar) - 1 < map2.get(leftChar))
                        formed--;
                    map1.put(leftChar, map1.get(leftChar) - 1);
                }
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
}
