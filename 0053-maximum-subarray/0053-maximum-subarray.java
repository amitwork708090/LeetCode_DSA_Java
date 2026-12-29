class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int crrSum = nums[0];

        for(int i=1; i<nums.length; i++) {
            crrSum = Math.max(nums[i], crrSum + nums[i]);
            maxSum = Math.max(crrSum, maxSum);
        }

        return maxSum;
    }
}