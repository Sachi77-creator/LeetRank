class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder s=new StringBuilder();
        StringBuilder t=new StringBuilder();
        for(String c:word1)
        {
            s.append(c);
        }
        for(String c:word2)
        {
            t.append(c);
        }
       return s.toString().equals(t.toString());
    }
}