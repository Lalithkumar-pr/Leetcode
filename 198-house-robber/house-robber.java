import java.util.Arrays;

class Solution {
    int rob(int ind, int[] nums, int[] dp) {
        if (ind >= nums.length) {
            return 0;
        }
        
        // 1. Return the cached result if already computed
        if (dp[ind] != -1) {
            return dp[ind];
        }
        
        int take = nums[ind] + rob(ind + 2, nums, dp);
        int skip = rob(ind + 1, nums, dp);
        
        // 2. Store and return the result
        return dp[ind] = Math.max(take, skip);
    }

    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        // Initialize with -1 to mark states as unvisited (since nums[i] >= 0)
        Arrays.fill(dp, -1); 
        return rob(0, nums, dp);
    }
}
