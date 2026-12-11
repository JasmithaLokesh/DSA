class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for(int num : matchsticks) {
            sum += num;
        }

        if(matchsticks.length < 4 || sum % 4 != 0) {
            return false;
        }

        Arrays.sort(matchsticks);

        int target = sum / 4;
        int[] sides = new int[4];

        return backtrack(matchsticks, matchsticks.length - 1, sides, target);
    }

    public boolean backtrack(int[] matchsticks, int index, int[] sides, int target) {
        if(index < 0) {
            return sides[0] == target && 
                   sides[1] == target &&
                   sides[2] == target &&
                   sides[3] == target;
        }

        for(int i = 0; i < 4; i++) {
            if(sides[i] + matchsticks[index] <= target) {
                sides[i] += matchsticks[index];

                if(backtrack(matchsticks, index - 1, sides, target)) {
                    return true;
                }

                sides[i] -= matchsticks[index];

                if(sides[i] == 0) {
                    break;
                }
            }
        }
        return false;
    }
}