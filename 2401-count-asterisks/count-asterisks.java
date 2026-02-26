class Solution {
    public int countAsterisks(String s) {
        int count = 0;
        boolean insidePipe = false;
        for (char ch : s.toCharArray()) {
            if (ch == '|') {
                insidePipe = !insidePipe; 
            }
            else if (ch == '*' && !insidePipe) {
                count++;
            }
        }
        return count;
    }
}