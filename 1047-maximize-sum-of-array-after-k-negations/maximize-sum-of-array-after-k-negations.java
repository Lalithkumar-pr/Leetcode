import java.util.*;

class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        for (int i=0; i < n &&  k > 0 ; i++){
            if (nums[i] < 0){
                nums[i] = -nums[i];
                k--;
            }
        }
        Arrays.sort(nums);
        if (k>0 && k%2!=0){
            nums[0]=-nums[0];
        }
        int sum=0;
        for (int i=0;i<n;i++){
            sum+=nums[i];
        }
        return sum;
    }
}