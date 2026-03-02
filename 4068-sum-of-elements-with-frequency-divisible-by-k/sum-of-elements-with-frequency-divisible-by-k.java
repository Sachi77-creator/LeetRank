class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        Arrays.sort(nums);  
        int sum = 0;
        int n = nums.length;
        int i = 0;
        
        while (i < n) {
            int current = nums[i];
            int count = 0;
            while (i < n && nums[i] == current) {
                count++;
                i++;
            }
            if (count % k == 0) {
                sum += current * count;
            }
        }
        return sum;
    }
}