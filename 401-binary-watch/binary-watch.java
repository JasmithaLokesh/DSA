class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();
        backtrack(turnedOn, 0, 0, 0, ans);
        return ans;
    }

    public void backtrack(int turnedOn, int index, 
                          int hour, int minute, List<String> ans) {

        if (hour > 11 || minute > 59) {
            return;
        }

        if (turnedOn == 0) {
            ans.add(hour + ":" + 
                   (minute < 10 ? "0" : "") + minute);
            return;
        }

        for (int i = index; i < 10; i++) {
            if (i < 4) {
                backtrack(turnedOn - 1, i + 1,
                          hour + (1 << i), minute, ans);
            } else {
                backtrack(turnedOn - 1, i + 1,
                          hour, minute + (1 << (i - 4)), ans);
            }
        }
    }
}