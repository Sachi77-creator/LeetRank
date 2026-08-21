class Solution {
    public String[] findRelativeRanks(int[] score) {
         int n=score.length;
         String[] ans= new String[n];  
         int[][] index=new int[n][2];
         for(int i=0;i<n;i++)
         { 
             index[i][0]=score[i];
             index[i][1]=i;
         }
         Arrays.sort(index,(a,b)->b[0]-a[0]);
         for(int i=0;i<n;i++)
         {
            int in=index[i][1];
            if(i==0)
            {
                ans[in]="Gold Medal";
            }
            else if(i==1)
            {
                ans[in]="Silver Medal";
            }
            else if(i==2)
            {
                ans[in]="Bronze Medal";
            }
            else
            {
                ans[in]=String.valueOf(i+1);
            }
         }
         return ans;
    }
}