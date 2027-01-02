class Solution {
    public boolean hasAlternatingBits(int n) {
        while (n != 0) {
            if ((n & 1) == ((n >> 1) & 1)) {
                return false;
            }

            n = n >> 1;
        }

        return true;
    }
}

// trick
// n & 1          // Last bit
// (n >> 1) & 1   // Second last bit
// (n >> 2) & 1   // Third last bit
// (n >> 3) & 1   // Fourth last bit