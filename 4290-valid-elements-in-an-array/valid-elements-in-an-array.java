class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n=nums.length;
        List<Integer> ans=new ArrayList<>();
        if (n == 1) {
            ans.add(nums[0]);
            return ans;
        }
        ans.add(nums[0]);
        for(int i=1;i<n-1;i++)
        {
           boolean set=true;
           for(int j=i-1;j>=0;j--)
           {
              if(nums[i]<=nums[j])
              {
                 set=false;
                 break;
              }
           }
           if(!set)
           {
              set=true;
              for(int k=i+1;k<n;k++)
              {
                  if(nums[i]<=nums[k])
                  {
                       set=false;
                       break;
                  }
              }
           }
           if(set)
           {
              ans.add(nums[i]);
           }
        }
        ans.add(nums[n-1]);
        return ans;
    }
}