class Solution {
    public int[] shuffle(int[] nums, int n) {
        int s=2*n;
        int[] result=new int[s];
        for(int i=0;i<s;i++)
        {
           if(i%2==0)
           result[i]=nums[i/2];
           else
           result[i]=nums[n++];
        }
        return result;
    }
}