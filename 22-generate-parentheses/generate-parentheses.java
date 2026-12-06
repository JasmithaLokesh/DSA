class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        backtrack(n, 0, 0, "", ans);
        return ans;
    }

    public static void backtrack(int n, int open, int close, String str, List<String> ans) {
        if(str.length() == 2 * n) {
            ans.add(str);
            return;
        }

        if(open < n) {
            backtrack(n, open + 1, close, str + "(", ans);
        }

        if(close < open) {
            backtrack(n, open, close + 1, str + ")", ans);
        }
    }
}