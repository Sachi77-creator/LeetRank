class Solution {
    public double average(int[] salary) {
        int l=salary.length;
        Arrays.sort(salary);
        double sum=0.0;
        for(int i=1;i<l-1;i++)
        {
            sum+=salary[i];
        }
        double count=l-2;
        return sum/count;
    }
}