class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();
        int len = words[0].length();
        int n = words.length;

        HashMap<String, Integer> map = new HashMap<>();

        for(String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for(int i = 0; i < len; i++) {
            HashMap<String, Integer> window = new HashMap<>();

            int left = i;
            int count = 0;

            for(int right = i; right + len <= s.length(); right += len) {
                String word = s.substring(right, right + len);

                if(map.containsKey(word)) {
                    window.put(word, window.getOrDefault(word, 0) + 1);
                    count++;

                    while(window.get(word) > map.get(word)) {
                        String temp = s.substring(left, left + len);
                        window.put(temp, window.get(temp) - 1);
                        left += len;
                        count--;
                    }

                    if(count == n) {
                        ans.add(left);
                    } 
                } else {
                        window.clear();
                        count = 0; 
                        left = right + len;
                }
            }
        }
        return ans;
    }
}