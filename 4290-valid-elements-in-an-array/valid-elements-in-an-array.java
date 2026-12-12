class Solution {
    public List<Integer> findValidElements(int[] nums) {
       int n=nums.length;
       List<Integer> ans=new ArrayList<>();
       int[] left=new int[n];
       int[] right=new int[n];
       left[0]=Integer.MIN_VALUE;
       right[n-1]=Integer.MIN_VALUE;
       for(int i=1;i<n;i++)
       {
            left[i]=Math.max(nums[i-1],left[i-1]);
       }
       for(int i=n-2;i>=0;i--)
       {
             right[i]=Math.max(nums[i+1],right[i+1]);
       }
       for(int i=0;i<n;i++)
       {
          if(nums[i]>left[i] || nums[i]>right[i])
          {
               ans.add(nums[i]);
          }
       }
       return ans;
    }
}