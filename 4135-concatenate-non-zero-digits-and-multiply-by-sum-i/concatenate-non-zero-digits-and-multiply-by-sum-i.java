class Solution {
    public long sumAndMultiply(int n) {
        long sum = 0;
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            int digit = n % 10;
            if (digit != 0) {
                sb.append(digit);
                sum += digit;
            }
            n /= 10;
        }
        if (sb.length() == 0) {
            return 0;
        }
        sb.reverse();
        long x = Long.parseLong(sb.toString());
        return x * sum;
    }
}