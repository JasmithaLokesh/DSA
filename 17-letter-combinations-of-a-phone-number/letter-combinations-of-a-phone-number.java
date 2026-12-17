class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();

        if(digits.length() == 0) {
            return ans;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(digits, mapping, 0, "", ans);

        return ans;
    }

    public void backtrack(String digits, String[] mapping, int index, String curr, List<String> ans) {
        if(index == digits.length()) {
            ans.add(curr);
            return;
        }

        String letters = mapping[digits.charAt(index) - '0'];

        for(int i = 0; i < letters.length(); i++) {
            backtrack(digits, mapping, index + 1, curr + letters.charAt(i), ans);
        }
    }
}