class Solution {
      private int reverse(int x)
        {
            int rev=0;
            while(x>0)
            {
            rev=rev*10+(x%10);
            x=x/10;
            }
            return rev;
        }
    public boolean sumOfNumberAndReverse(int num) {
        for(int i=0;i<=num;i++)
        {
            if(reverse(i)+i==num)
            {
                return true;
            }
        }
        return false;
    }
}