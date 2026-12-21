class Solution {
    public String shortestSuperstring(String[] words) {
        int n = words.length;
        int[][] overlap = new int[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(i == j) continue;

                for(int k = Math.min(words[i].length(), words[j].length()); k > 0; k--) {
                    if(words[i].endsWith(words[j].substring(0, k))) {
                        overlap[i][j] = k;
                        break;
                    }
                }
            }
        }
        String[][] dp = new String[1 << n][n];

        for(int i = 0; i < n; i++) {
            dp[1 << i][i] = words[i];
        }

        for(int mask = 1; mask < (1 << n); mask++) {
            for(int i = 0; i < n; i++) {
                if(dp[mask][i] == null) continue;

                for(int j = 0; j < n; j++) {
                    if((mask & (1 << j)) != 0) continue;

                    int newMask = mask | (1 << j);

                    String str = dp[mask][i] + words[j].substring(overlap[i][j]);

                    if(dp[newMask][j] == null || str.length() < dp[newMask][j].length()) {
                        dp[newMask][j] = str;
                    }
                }
            }
        }
        String ans = null;
        int fullMask = (1 << n) - 1;

        for(int i = 0; i < n; i++) {
            if(dp[fullMask][i] != null && (ans == null || dp[fullMask][i].length() < ans.length())) {
                ans = dp[fullMask][i];
            }
        }
        return ans;
    }
}