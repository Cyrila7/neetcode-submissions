class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] memo =  new int[cost.length];
        Arrays.fill(memo, -1);
        return Math.min(helper(memo, cost, 0), helper(memo, cost, 1));
    }

    private int helper(int[] memo, int[]cost, int i) {
        if(i >= cost.length) {
            return 0;
        }

        if(memo[i] != -1) {
            return memo[i];
        }

        int oneStep = helper(memo, cost, i + 1);
        int twoSteps = helper(memo, cost, i + 2);

        memo[i] = cost[i] +  Math.min(oneStep, twoSteps);

        return memo[i];
    }
}