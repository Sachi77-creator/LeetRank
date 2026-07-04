class Solution {
    public boolean validDigit(int n, int x) {
        boolean ans=false;
        int s=0;
        while(n!=0)
        {
             s=n%10;
            if(s==x)
            {
               ans=true;
            }
            n=n/10;
        }
        if(ans && s!=x)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}