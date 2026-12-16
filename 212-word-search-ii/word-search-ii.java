class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    public List<String> findWords(char[][] board, String[] words) {
        List<String> ans = new ArrayList<>();
        TrieNode root = new TrieNode();

        for(String word : words) {
            TrieNode curr = root;

            for(char ch : word.toCharArray()) {
                int idx = ch - 'a';

                if(curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.word = word;
        }
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, ans);
            }
        }
        return ans;
    }

    public void dfs(char[][] board, int row, int col, TrieNode node, List<String> ans) {
        if(row < 0 || col < 0 || row >= board.length || col >= board[0].length || board[row][col] == '#') {
            return;
        }
        char ch = board[row][col];

        if(node.children[ch - 'a'] == null) {
            return;
        }

        node = node.children[ch - 'a'];

        if(node.word != null) {
            ans.add(node.word);
            node.word = null;
        }

        board[row][col] = '#';

        dfs(board, row + 1, col, node, ans);
        dfs(board, row - 1, col, node, ans);
        dfs(board, row, col + 1, node, ans);
        dfs(board, row, col - 1, node, ans);

        board[row][col] = ch;
    }
}