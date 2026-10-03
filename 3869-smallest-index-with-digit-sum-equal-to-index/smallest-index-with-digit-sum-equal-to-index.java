class Solution {
    public int smallestIndex(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            int ns=nums[i];
            while(ns>0)
            {
                int s=ns%10;
                sum+=s;
                ns=ns/10;
            }
            if(i==sum)
               return i;
        }
        return -1;
    }
}