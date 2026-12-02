class Solution {
    static void backtrack(int p, int opened, int closed, List<String> res, StringBuilder sb) {
        if (closed==p) {
            res.add(sb.toString());
            return;
        }
        if (opened<p) {
            sb.append('(');
            backtrack(p, opened+1, closed, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (opened>closed){
            sb.append(')');
            backtrack(p, opened, closed+1, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static List<String> generateParenthesis(int n) {
        ArrayList<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        backtrack(n, 0, 0, res, sb);
        return res;
    }
}
