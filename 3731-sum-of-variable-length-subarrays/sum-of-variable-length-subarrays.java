class Solution {
    public int subarraySum(int[] nums) {
         int n = nums.length;
         long[] prefix = new long[n];
         prefix[0] = nums[0];
         for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            int start = Math.max(0, i - nums[i]);
            long subarraySum;
            if (start > 0) {
                subarraySum = prefix[i] - prefix[start - 1];
            } else {
                subarraySum = prefix[i];
            }
            totalSum += subarraySum;
        }
        return (int)totalSum;
    }
}