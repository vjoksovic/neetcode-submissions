class Solution {
        public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < tokens.length; i++) {
            try {
                stack.push(Integer.parseInt(tokens[i]));
            } catch (NumberFormatException e) {
                int num2 = stack.pop();
                int num1 = stack.pop();
                int res=calculate(num1, num2, tokens[i]);
                stack.push(res);
            }
        }
        return stack.peek();
    }

    private static int calculate (int i, int j, String op) {
        return switch (op) {
            case "+" -> i + j;
            case "-" -> i - j;
            case "*" -> i * j;
            case "/" -> i / j;
            default -> 0;
        };
    }
}
