class Solution {
    public long pickGifts(int[] gifts, int k) {
        int n=gifts.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> b -a);
        for(int gift:gifts)
        {
            pq.offer(gift);
        }
        long sum=0;
        while(k!=0)
        {
            int first=pq.poll();
            double square=Math.floor(Math.sqrt(first));
            pq.offer((int)square);
            k--;
        }
        while(!pq.isEmpty())
        {
            sum+=pq.poll();
        }
        return sum;
    }
}