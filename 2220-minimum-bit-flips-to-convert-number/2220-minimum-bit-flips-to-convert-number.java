class Solution {
    public int minBitFlips(int start, int goal) {
        int ans = 0;

        while (start != 0 || goal != 0) {
            if ((start & 1) != (goal & 1)) {
                ans++;
            }

            start >>= 1;
            goal >>= 1;
        }

        return ans;
    }
}

// logic : 
// start = 10 = 1010
// goal  =  7 = 0111
// means jitna bits ka diff st and goal ke binary me hoga utne bits flip krna padega isliye directly yhi nikalo ki kitne bits alag hain simple