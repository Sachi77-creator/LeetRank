class Solution {
    public int lastStoneWeight(int[] stones) {
        int n=stones.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->
        Integer.compare(b,a)
        );
        for(int num:stones)
        {
            pq.offer(num);
        }
        while(pq.size()>1)
        {
            int first=pq.poll();
            int second=pq.poll();
            if(first!=second)
            {
                pq.offer(first-second);
            }
        }
        return pq.isEmpty()?0:pq.peek();
    }
}