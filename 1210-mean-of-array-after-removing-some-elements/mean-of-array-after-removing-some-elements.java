class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);
        int n=arr.length;
        int k=n/20;
        double ans=0.0;
        int c=0;
        for(int i=k;i<n-k;i++)
        {
           ans+=arr[i];
           c++;
        }
        return ans/c;
    }
}