class Solution {
    public boolean isFascinating(int n) {
        int two=2*n;
        int three=3*n;
        String result=String.valueOf(n)+String.valueOf(two)+String.valueOf(three);
        if(result.length()!=9)
         return false;
         boolean[] seen=new boolean[10];
         for(char c:result.toCharArray())
         {
             if(c=='0')
              return false;
             int digit=c-'0';
             if(seen[digit])
              return false;
            seen[digit]=true;
         }
         return true;
    }
}