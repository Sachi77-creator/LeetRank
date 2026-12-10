class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        int l=word1.length();
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        for(int i=0;i<l;i++)
        {
            char c1=word1.charAt(i);
            char c2=word2.charAt(i);
            freq1[c1-'a']++;
            freq2[c2-'a']++;
        }
        for(int i=0;i<26;i++)
        {
            int diff=0;
            int s=Math.abs(freq1[i]-freq2[i]);
            if(s>3)
            {
                return false;
            }
        }
        return true;
    }
}