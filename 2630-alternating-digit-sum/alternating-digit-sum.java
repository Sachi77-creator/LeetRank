class Solution {
    public int alternateDigitSum(int n) {
        int sum=0,sign=1;
        String str=String.valueOf(n);
        for(int i=0;i<str.length();i++)
        {
            int digit=str.charAt(i)-'0';
            sum+=sign*digit;
            sign=-sign;
        }
        return sum;
    }
}