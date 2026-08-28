class Solution {
    public boolean isSubsequence(String s, String t) {
        int l1=s.length();
        int l2=t.length();
        int i=0,j=0;
        boolean found=false;
            while(j<l2 && i<l1)
            {
                if(s.charAt(i)==t.charAt(j))
                {
                    i++;
                    j++;
                }
                else
                {
                    j++;
                }
            }
            if(i==l1)
            {
                found=true;
            }
               return found;
        }
}