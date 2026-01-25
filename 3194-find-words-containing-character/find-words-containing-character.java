class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result=new ArrayList<>();
        int l=words.length;
        for(int i=0;i<l;i++)
        {
            if(words[i].indexOf(x)!=-1)
            {
                result.add(i);
            }
        }
        return result;
    }
}