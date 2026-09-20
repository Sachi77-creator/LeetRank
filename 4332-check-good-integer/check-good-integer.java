class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0;
        int square=0;
        while(n!=0)
        {
           sum+=n%10;
           square+=(int)Math.pow(n%10,2);
           n=n/10;
        }
        return square-sum>=50;
    }
}