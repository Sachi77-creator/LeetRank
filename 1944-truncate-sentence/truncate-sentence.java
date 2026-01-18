class Solution {
    public String truncateSentence(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (char c : s.toCharArray()) {
            if (c == ' ') {
                count++;
                if (count == k) break;
            }
            sb.append(c);
        }

        return sb.toString();
    }
}
