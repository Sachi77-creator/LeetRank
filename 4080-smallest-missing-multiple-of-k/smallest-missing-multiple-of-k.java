class Solution {
    public int missingMultiple(int[] nums, int k) {
       HashSet<Integer> set=new HashSet<>();
       for(int i=0;i<nums.length;i++)
       {
          set.add(nums[i]);
       }
       int product=k,j=2,ans=0;
       while(true)
       {
          if(set.contains(product))
          {
             product=k*j;
             j++;
          }
          else
          {
             ans=product;
             break;
          }
       }
       return ans;
    }
}