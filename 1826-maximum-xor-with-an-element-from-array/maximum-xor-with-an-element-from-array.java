import java.util.*;

class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }
    TrieNode root = new TrieNode();

    public void insert(int num) {
        TrieNode curr = root;

        for(int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;

            if(curr.children[bit] == null) {
                curr.children[bit] = new TrieNode();
            }
            curr = curr.children[bit];
        }
    }

    public int getMaxXor(int num) {
        TrieNode curr = root;
        int maxXor = 0;

        for(int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int opposite = 1 - bit;

            if(curr.children[opposite] != null) {
                maxXor |= (1 << i);
                curr = curr.children[opposite];
            } else {
                curr = curr.children[bit];
            }
        }
        return maxXor;
    }


    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);

        int n = nums.length;
        int q = queries.length;

        int[][] offline = new int[q][3];
        int[] ans = new int[q];

        for(int i = 0; i < q; i++) {
            offline[i][0] = queries[i][0];
            offline[i][1] = queries[i][1];
            offline[i][2] = i;
        }
        Arrays.sort(offline, (a, b) -> Integer.compare(a[1], b[1]));

        int index = 0;

        for(int[] query : offline) {
            int x = query[0];
            int m = query[1];
            int originalIndex = query[2];

            while(index < n && nums[index] <= m) {
                insert(nums[index]);
                index++;
            }

            if(index == 0) {
                ans[originalIndex] = -1;
            } else {
                ans[originalIndex] = getMaxXor(x);
            }
        }
        return ans;
    }
}