class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] temp=arr.clone();
        Arrays.sort(temp);
        int rank=1;
        for(int x:temp)
        {
            if(!map.containsKey(x))
            {
                map.put(x,rank++);
            }
        }
        for(int i=0;i<n;i++)
        {
            arr[i]=map.get(arr[i]);
        }
        return arr;
    }
}