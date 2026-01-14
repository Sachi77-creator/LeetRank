import java.util.*;

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> l = new ArrayList<>();
        
        Arrays.sort(nums);
        
        int small = nums[0];
        
        for (int i = 0; i < nums.length; i++) {
            while (nums[i] > small) {
                l.add(small);
                small++;
            }
            small++; 
        }
    
        return l;
    }
}
