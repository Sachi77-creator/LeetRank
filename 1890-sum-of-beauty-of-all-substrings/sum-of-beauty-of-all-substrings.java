class Solution {
    public int beautySum(String s) {
        int l=s.length();
        int sum=0;
        for(int i=0;i<l;i++)
        {
           int[] freq=new int[26];
           for(int j=i;j<l;j++)
           {
               freq[s.charAt(j)-'a']++;
               int minFreq=Integer.MAX_VALUE;
               int maxFreq=0;
               for(int k=0;k<26;k++)
               {
                  if(freq[k]>0)
                  {
                     minFreq=Math.min(minFreq,freq[k]);
                     maxFreq=Math.max(maxFreq,freq[k]);
                  }
               }
                sum+=(maxFreq-minFreq);
           }
        }
        return sum;
    }
}