class Solution {
    public int reverseBits(int n) {
        StringBuilder sb = new StringBuilder();

        // Step 1: Convert to binary using %2 and /2 for 32 bits
        long num = n & 0xFFFFFFFFL; // treat n as unsigned
        for (int i = 0; i < 32; i++) {
            sb.append(num % 2);   // get least significant bit
            num = num / 2;        // divide by 2
        }

        // Step 2: The string is already reversed (LSB first)
        String reversedBinary = sb.toString();

        // Step 3: Convert binary string to decimal
        long result = Long.parseLong(reversedBinary, 2);

        return (int) result;   // cast back to int
    }
}
