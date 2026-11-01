
class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            int s = nums[i];
            int c = 0;
            int large = 0;
            while (s != 0) {
                large = Math.max(large, s % 10);
                s = s / 10;
                c++;
            }
            StringBuilder sb = new StringBuilder();

            while (c != 0) {
                sb.append(large);
                c--;
            }

            sum += Integer.parseInt(sb.toString());
        }

        return sum;
    }
}
