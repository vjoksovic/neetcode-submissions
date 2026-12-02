class Solution {
      public boolean isValid(String s) {
        if (s.isEmpty())
            return true;
        Stack<Character> stack = new Stack<>();
        HashMap<Character, Character> map = new HashMap<>();
        map.put('[',']');
        map.put('{','}');
        map.put('(',')');
        for (int i = s.length()-1; i >=0; i--) {
            char c = s.charAt(i);
            if (!stack.empty() && map.containsKey(c)) {
                if (stack.peek() == map.get(c)) 
                    stack.pop();
                else return false;
            }
            else
                stack.push(c);
        }
        return stack.isEmpty();
    }
}
