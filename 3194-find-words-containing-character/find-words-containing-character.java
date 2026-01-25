class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result=new ArrayList<>();
        int l=words.length;
        for(int i=0;i<l;i++)
        {
            char[]c=words[i].toCharArray();
            for(int j=0;j<c.length;j++)
            {
                if(c[j]==x){
                result.add(i);
                break;}
            }
        }
        return result;
    }
}