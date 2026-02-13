class Solution {
    public long countGoodIntegers(int n, int k) {
        Set<String> validDigitMultisets = new HashSet<>();
        int halfLen = (n + 1) / 2;
        int start = (int)Math.pow(10, halfLen - 1);
        int end = (int)Math.pow(10, halfLen);
        for (int half = start; half < end; half++) {
            String firstHalf = String.valueOf(half);
            String secondHalf = new StringBuilder(firstHalf.substring(0, n / 2))
                                .reverse().toString();
            String palindrome = firstHalf + secondHalf;
            long num = Long.parseLong(palindrome);
            if (num % k == 0) {
                char[] arr = palindrome.toCharArray();
                Arrays.sort(arr);
                validDigitMultisets.add(new String(arr));
            }
        }
        long result = 0;
        for (String digits : validDigitMultisets) {
            result += countPermutations(digits);
        }
        return result;
    }
    private long countPermutations(String digits) {
        int[] freq = new int[10];
        for (char c : digits.toCharArray()) {
            freq[c - '0']++;
        }
        int n = digits.length();
        long total = factorial(n);
        for (int f : freq) {
            total /= factorial(f);
        }
        if (freq[0] > 0) {
            freq[0]--;
            long invalid = factorial(n - 1);
            for (int f : freq) {
                invalid /= factorial(f);
            }
            total -= invalid;
        }
        return total;
    }
    private long factorial(int x) {
        long res = 1;
        for (int i = 2; i <= x; i++)
            res *= i;
        return res;
    }
}