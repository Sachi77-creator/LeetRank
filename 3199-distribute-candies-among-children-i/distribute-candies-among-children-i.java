class Solution {
    public int distributeCandies(int n, int limit) {
        int count = 0;
        for (int x = 0; x <= limit; x++) {
            int remaining = n - x;
            int minY = Math.max(0, remaining - limit);
            int maxY = Math.min(limit, remaining);
            if (minY <= maxY) {
                count += (maxY - minY + 1);
            }
        }
        return count;
    }
}