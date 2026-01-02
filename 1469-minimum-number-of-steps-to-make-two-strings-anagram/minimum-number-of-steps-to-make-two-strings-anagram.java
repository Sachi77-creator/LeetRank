class Solution {
    public int minSteps(String s, String t) {
        if(s.length()!=t.length())
          return 0;
        char[] e1=s.toCharArray();
        char[] e2=t.toCharArray();
        int[] a=new int[26];
        for(int i=0;i<e1.length;i++)
        {
            a[e1[i]-'a']++;
        }
        for(int i=0;i<e2.length;i++)
        {
            a[e2[i]-'a']--;
        }
        int steps=0;
        for(int r:a)
        {
          if(r>0)
          {
            steps+=r;
          }
        }
        return steps;
    }
}