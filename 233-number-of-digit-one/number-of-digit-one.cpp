class Solution {
public:
    int countDigitOne(int n) {
        long long count = 0;
        for(long long place = 1; place <= n; place *= 10) {
            long long left = n / (place * 10);
            long long current = (n / place) % 10;
            long long right = n % place;
            if(current == 0) {
                count += left * place;
            }
            else if(current == 1) {
                count += left * place + right + 1;
            }
            else {
                count += (left + 1) * place;
            }
        }
        return count;
    }
};