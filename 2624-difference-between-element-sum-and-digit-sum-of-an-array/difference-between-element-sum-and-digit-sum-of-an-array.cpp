class Solution {
public:
    int differenceOfSum(vector<int>& nums) {
        int n=nums.size();
        int esum=0,dsum=0;
        for(int i=0;i<n;i++)
        {
             esum+=nums[i];
             int s=nums[i];
             while(s!=0)
             {
                dsum+=s%10;
                s=s/10;
             }
        }
        return abs(esum-dsum);
    }
};