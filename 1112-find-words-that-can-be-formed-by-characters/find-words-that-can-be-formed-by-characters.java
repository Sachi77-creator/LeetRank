class Solution {
    public int countCharacters(String[] words, String chars) {
      int[] freq=new int[26];
      for(int i=0;i<chars.length();i++)
      {
          freq[chars.charAt(i)-'a']++;
      }
      int sum=0;
      for(String word:words)
      {
          int[] temp=new int[26];
          boolean found=true;
          for(char c:word.toCharArray())
          {
             temp[c-'a']++;
             if(temp[c-'a']>freq[c-'a'])
             {
                found=false;
                break;
             }
          }
          if(found)
          {
            sum+=word.length();
          }
      }
      return sum;
    }
}