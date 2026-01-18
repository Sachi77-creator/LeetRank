class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int sum=0,count=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
            if(sum==0)
             count++;
        }
        return count;
    }
}