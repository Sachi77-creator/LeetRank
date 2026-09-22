class Solution {
    public int[] sortArrayByParity(int[] nums) {
        if(nums.length==1)
        {
            return new int[]{nums[0]};
        }
        int n=nums.length;
        int i=0;
        int j=n-1;
        int[] ans=new int[n];
        for(int num:nums)
        {
            if(num%2!=0)
            {
                ans[j]=num;
                j--;
            }
            else
            {
                ans[i]=num;
                i++;
            }
        }
        return ans;
    }
}