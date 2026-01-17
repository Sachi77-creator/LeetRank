class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] n = new int[26];
        for (char c : s.toCharArray()) {
            n[c - 'a']++;
        }
        int freq = 0;
        for (int i : n) {
            if (i != 0) {
                if (freq == 0)
                    freq = i;
                else if (i != freq)
                    return false;
            }
        }
        return true;
    }
}
