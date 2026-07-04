class Solution {
    public int digitFrequencyScore(int n) {
      int[] freq=new int[10];
      while(n!=0)
      {
         freq[n%10]++;
         n=n/10;
      }
      int sum=0;
      for(int d=0;d<=9;d++)
      {
        sum+=d*freq[d];
      }
      return sum;
    }
}