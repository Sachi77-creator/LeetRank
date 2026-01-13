class Solution {
    public int gcdOfOddEvenSums(int n) {
        int odd=0,even=0;
        odd=n*n;
        even=n*(n+1);
        while(even!=0)
        {
            int temp=even;
            even=odd%even;
            odd=temp;
        }
        return odd;
    }
}