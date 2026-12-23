class Solution {
    public int largestAltitude(int[] gain) {
        int curr = 0;
        int high = 0;
        for (int num : gain) {
            curr += num;
            high = Math.max(high, curr);
        }

        return high;
    }
}