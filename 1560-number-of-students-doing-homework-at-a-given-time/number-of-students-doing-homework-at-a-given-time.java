class Solution {
    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
        int c=0;
        int m=startTime.length;
        int n=endTime.length;
        if(m!=n)
           return 0;
        for(int i=0;i<m;i++)
        {
          if(startTime[i]<=queryTime && endTime[i]>=queryTime)
          {
             c++;
          }
        }
        return c;
    }
}