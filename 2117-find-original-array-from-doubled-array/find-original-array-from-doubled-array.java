import java.util.*;

class Solution {
    public int[] findOriginalArray(int[] changed) {
        int n = changed.length;
        if (n % 2 != 0) return new int[0];

        Arrays.sort(changed);
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : changed) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // 🔥 Special handling for zero
        if (freq.containsKey(0) && freq.get(0) % 2 != 0) {
            return new int[0];
        }

        int[] original = new int[n / 2];
        int k = 0;

        for (int x : changed) {
            if (freq.get(x) == 0) continue;

            int doubleX = 2 * x;

            if (!freq.containsKey(doubleX) || freq.get(doubleX) == 0) {
                return new int[0];
            }

            // prevent overflow
            if (k >= original.length) return new int[0];

            original[k++] = x;
            freq.put(x, freq.get(x) - 1);
            freq.put(doubleX, freq.get(doubleX) - 1);
        }

        return original;
    }
}
