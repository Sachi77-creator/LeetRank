class Solution {
    public int numberOfSpecialChars(String word) {
        int count = 0;

        for(char ch = 'a'; ch<='z'; ch++){
            if(word.indexOf(ch) != -1 && word.indexOf(ch - 32) != -1){
                count++;
            }
        }

        return count;
    }
}