class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        int product=1;
        int i=1;
        for(char c:s.toCharArray())
        {
            int n='z'-c+1;
            sum+=n*i;
            i++;
        }
        return sum;
    }
}