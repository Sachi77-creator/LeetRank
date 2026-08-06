class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        PriorityQueue<Integer> q=new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
        int[] ans=new int[k];
        for(int key:map.keySet())
        {
            q.offer(key);
        }
        for(int i=0;i<k;i++)
        {
            ans[i]=q.poll();
        }
        return ans;
    }
}