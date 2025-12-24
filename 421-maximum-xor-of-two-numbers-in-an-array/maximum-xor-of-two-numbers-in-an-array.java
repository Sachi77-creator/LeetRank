class Solution {
    public int findMaximumXOR(int[] nums) {
        int max = 0;
        int mask = 0;

        // integers are up to 31 bits
        for (int bit = 31; bit >= 0; bit--) {
            mask |= (1 << bit);
            HashSet<Integer> set = new HashSet<>();

            for (int num : nums) {
                set.add(num & mask);
            }

            int candidate = max | (1 << bit);

            for (int prefix : set) {
                if (set.contains(prefix ^ candidate)) {
                    max = candidate;
                    break;
                }
            }
        }
        return max;
    }
}
