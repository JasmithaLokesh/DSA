class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), ans);
        return ans;
    }

    public void backtrack(String s, int start, List<String> path, List<List<String>> ans) {
        if(start == s.length()) {
            ans.add(new ArrayList<>(path));
            return;
        }

        for(int i = start; i < s.length(); i++) {
            if(isPalindrome(s, start, i)) {
                path.add(s.substring(start, i + 1));

                backtrack(s, i + 1, path, ans);
                path.remove(path.size() - 1);
            }
        }
    }

    public boolean isPalindrome(String s, int left, int right) {
        while(left < right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}