class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int n = grid.length;
        int total = n * n;

        long expectedSum = (long) total * (total + 1) / 2;
        long expectedSquareSum = (long) total * (total + 1) * (2 * total + 1) / 6;

        long actualSum = 0;
        long actualSquareSum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int x = grid[i][j];

                actualSum += x;
                actualSquareSum += (long) x * x;
            }
        }

        // repeated - missing
        long diff = actualSum - expectedSum;

        // repeated² - missing²
        long squareDiff = actualSquareSum - expectedSquareSum;

        // repeated + missing
        long sum = squareDiff / diff;

        int repeated = (int) ((diff + sum) / 2);
        int missing = (int) ((sum - diff) / 2);

        return new int[] { repeated, missing };
    }
}