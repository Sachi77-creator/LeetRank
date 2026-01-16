class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb = new StringBuilder();
        StringBuilder word = new StringBuilder();
        int n = k;
        for (char c : s.toCharArray()) {
            if (k > 0) {
                word.append(c);
                k--;
            }
        }
        sb.append(word.reverse());
        for (int i = n; i < s.length(); i++) {
            char c = s.charAt(i);   
            sb.append(c);
        }

        return sb.toString();
    }
}