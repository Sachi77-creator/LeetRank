class Solution {
    public int minMoves(int[] nums) {
        int min=nums[0];
        int moves=0,n=nums.length;
        for(int i=1;i<n;i++)
        {
            if(nums[i]<min)
            {
                min=nums[i];
            }
        }
        for(int i=0;i<n;i++)
        {
            moves+=nums[i]-min;
        }
        return moves;
    }
}