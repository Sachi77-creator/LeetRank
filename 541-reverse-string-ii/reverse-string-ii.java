class Solution {
    public String reverseStr(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for (int i = 0; i < n; i += 2 * k) {
            StringBuilder word = new StringBuilder();
            for (int j = i; j < i + k && j < n; j++) {
                word.append(s.charAt(j));
            }
            sb.append(word.reverse());
            for (int j = i + k; j < i + 2 * k && j < n; j++) {
                sb.append(s.charAt(j));
            }
        }
        return sb.toString();
    }
}
