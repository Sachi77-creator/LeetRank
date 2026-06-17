class Solution {
    public int[][] generateMatrix(int n) {

        int[][] ans = new int[n][n];

        int top = 0;
        int bottom = n - 1;

        int left = 0;
        int right = n - 1;

        int k = 1;

        while (top <= bottom && left <= right) {

            // Top Row
            for (int j = left; j <= right; j++) {
                ans[top][j] = k++;
            }
            top++;

            // Right Column
            for (int i = top; i <= bottom; i++) {
                ans[i][right] = k++;
            }
            right--;

            // Bottom Row
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    ans[bottom][j] = k++;
                }
                bottom--;
            }

            // Left Column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ans[i][left] = k++;
                }
                left++;
            }
        }

        return ans;
    }
}