class Solution {
    public int findDuplicate(int[] nums) {
        int n=0;
        boolean[] seen=new boolean[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(seen[nums[i]])
            {
              n=nums[i];
              break;
            }
            else
              seen[nums[i]]=true;
        }
        return n;
    }
}