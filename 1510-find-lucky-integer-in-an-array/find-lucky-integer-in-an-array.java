class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        for(int a:arr)
        {
            freq.put(a,freq.getOrDefault(a,0)+1);
        }
        int result=-1;
        for(int key:freq.keySet())
        {
            if(key==freq.get(key))
            {
                result=Math.max(result,key);
            }
        }
        return result;
    }
}