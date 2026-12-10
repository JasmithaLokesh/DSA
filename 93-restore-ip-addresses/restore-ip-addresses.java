class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        backtrack(s, 0, 0, "", ans);
        return ans;
    }

    public void backtrack(String s, int index, int parts, String ip, List<String> ans) {
        if(parts == 4 && index == s.length()) {
            ans.add(ip.substring(0, ip.length() - 1));
            return;
        }

        if(parts == 4 || index == s.length()) {
            return;
        }

        for(int i = index; i < s.length() && i < index + 3; i++) {
            String part = s.substring(index, i + 1);

            if(part.length() > 1 && part.charAt(0) == '0') {
                break;
            }

            if(Integer.parseInt(part) > 255) {
                break;
            }
            backtrack(s, i + 1, parts + 1, ip + part + ".", ans);
        }
    }
}