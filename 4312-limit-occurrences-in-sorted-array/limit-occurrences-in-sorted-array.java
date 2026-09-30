class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        int write = 0;
        for (int i = 0; i < nums.length; i++) {
            if (write < k || nums[i] != nums[write - k]) {
                nums[write] = nums[i];
                write++;
            }
        }
        return java.util.Arrays.copyOf(nums, write);
    }
}