class Solution {
public:
    bool isSameAfterReversals(int num) {
        if (num == 0)
            return true;
        int r, rev = 0;
        int n = num, temp = num;
        while (n > 0) {
            r = n % 10;
            rev = rev * 10 + r;
            n = n / 10; 
        }
        int s, re = 0;    
        while (rev > 0) { 
            s = rev % 10;
            re = re * 10 + s;
            rev = rev / 10;
        }
        return re == temp;
    }
};
