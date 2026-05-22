class Solution {
    public int mostWordsFound(String[] sentences) {
        int count=0;
        int maxcount=0;
        for(int i=0;i<sentences.length;i++)
        {
            String[] words=sentences[i].split(" ");
            count=words.length;
            maxcount=Math.max(maxcount,count);

        }
        return maxcount;
    }
}