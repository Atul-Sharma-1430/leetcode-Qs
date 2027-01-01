class Solution {
    public int hammingWeight(int n) {

        // Left Shift (<< k) → Multiply by 2^k
        // Right Shift (>> k) → Divide by 2^k (integer division)

        // eg: 
        // int n = 16;
        // System.out.println(n << 2); ==> 16 * 2^2 = 64
        // System.out.println(n >> 2); ==> 16 / 2^2 = 4

        int count = 0;
        while (n > 0) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >> 1;
        }

        return count;











        // int count = 0;

        // while (n != 0) {
        //     int rem = n % 2;

        //     if (rem == 1) {
        //         count++;
        //     }

        //     n = n / 2;
        // }

        // return count;
    }
}