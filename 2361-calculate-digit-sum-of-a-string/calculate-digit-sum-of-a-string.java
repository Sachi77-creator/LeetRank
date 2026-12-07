
class Solution {
    public String digitSum(String s, int k) {
        StringBuilder sb = new StringBuilder();
        StringBuilder real = new StringBuilder();

        while (s.length() > k) {
            real.setLength(0);

            for (int i = 0; i < s.length(); i++) {
                sb.append(s.charAt(i));

                if (sb.length() == k || i == s.length() - 1) {
                    int n = 0;

                    for (int j = 0; j < sb.length(); j++) {
                        n += sb.charAt(j) - '0';
                    }

                    real.append(n);
                    sb.setLength(0);
                }
            }

            s = real.toString();
        }

        return s;
    }
}
