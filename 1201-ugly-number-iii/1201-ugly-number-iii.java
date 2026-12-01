class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        // Binary Search ki range 
        long low = 1;
        long high = 2000000000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            // Mid tak kitne numbers a, b ya c se divisible hain
            long count = mid / a + mid / b + mid / c
                    - mid / lcm(a, b)
                    - mid / lcm(b, c)
                    - mid / lcm(a, c)
                    + mid / lcm(lcm(a, b), c);

            // Agar count n ke equal ya greater hai Toh answer mid ya mid se chhota ho sakta hai
            if (count >= n) {
                high = mid;
            }
            // Agar count n se chhota hai toh bigger number search karenge
            else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}