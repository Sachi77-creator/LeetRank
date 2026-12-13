
class Solution {
    public double average(int[] salary) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int num : salary) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            sum += num;
        }
        return (double)(sum - min - max) / (salary.length - 2);
    }
}
