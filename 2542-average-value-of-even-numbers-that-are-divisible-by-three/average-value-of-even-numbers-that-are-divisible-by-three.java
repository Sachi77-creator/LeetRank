class Solution {
    public int averageValue(int[] nums) {
        int n=nums.length;
        int sum=0,c=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]%2==0 && nums[i]%3==0)
            {
                sum+=nums[i];
                c++;
            }
        }
        if(sum==0 || c==0)
        return 0;
        else{
        int average=sum/c;
        return average;
        }
    }
}