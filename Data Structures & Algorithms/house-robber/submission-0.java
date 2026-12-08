class Solution {
    public int rob(int[] nums) {
        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);
        return helper(memo, nums, 0);
    }

    private int helper(int[]memo, int[] nums, int i) {
        if(i >= nums.length) {
            return 0;
        }

        if(memo[i] != -1) {
            return memo[i];
        }

        int rob = nums[i] + helper(memo, nums, i + 2);
        int skip = helper(memo, nums, i + 1);

        memo[i] = Math.max(skip, rob);

        return memo[i]; 

    }
}