class Solution {
    public int[] numberGame(int[] nums) {
        int n=nums.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int[] arr=new int[n];
        for(int num:nums)
        {
            pq.offer(num);
        }
        int k=0;
        for(int i=0;i<n/2;i++)
        {
            int first=pq.poll();
            int second=pq.poll();
            arr[k++]=second;
            arr[k++]=first;
        }
        return arr;
    }
}