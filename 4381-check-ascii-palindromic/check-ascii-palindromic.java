
class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder binary = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            String bits = Integer.toBinaryString(s.charAt(i));
            while (bits.length() < 8) {
                bits = "0" + bits;
            }
            binary.append(bits);
        }
        int i = 0;
        int j = binary.length() - 1;
        while (i < j) {
            if (binary.charAt(i) != binary.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
