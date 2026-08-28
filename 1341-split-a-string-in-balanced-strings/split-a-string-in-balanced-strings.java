class Solution {
    public int balancedStringSplit(String s) {
        int l=s.length();
        int count=0,balance=0;
        for(int i=0;i<l;i++)
        {
            if(s.charAt(i)=='R')
            {
                balance++;
            }
            else
            {
                balance--;
            }
            if(balance==0)
               count++;
        }
        return count;
    }
}