class Solution {
    public int[] findDegrees(int[][] matrix) {
        int r=matrix.length;
        int c=matrix[0].length;
        int[] ans=new int[r];
        for(int i=0;i<r;i++)
        {
            int s=0;
           for(int j=0;j<c;j++)
           {
              if(matrix[i][j]==1)
              {
                s++;
              }
           }
           ans[i]=s;
        }
        return ans;
    }
}