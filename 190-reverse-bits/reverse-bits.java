class Solution {
    public int reverseBits(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 32; i++)
        {  
            sb.append((n >> i) & 1);
        }
        return (int) Long.parseLong(sb.toString(), 2);
    }
}
