class Solution {
     public static boolean isPalindrome(String s) {
        int j= s.length() - 1;
        int i = 0;
        while (i < j) {
            if (!alphaNum(s.charAt(i))) {
                i++;
                continue;
            }
            if (!Character.isLetter(s.charAt(j))) {
                j--;
                continue;
            }
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static boolean alphaNum(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }


}
