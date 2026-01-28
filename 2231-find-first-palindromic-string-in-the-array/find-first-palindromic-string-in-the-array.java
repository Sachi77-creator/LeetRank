class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            StringBuilder sb=new StringBuilder();
            for(char c:words[i].toCharArray())
            {
                 sb.append(c);
            }
            if(words[i].equals(sb.reverse().toString()))
            {
                return words[i];
            }
        }
        return "";
    }
}