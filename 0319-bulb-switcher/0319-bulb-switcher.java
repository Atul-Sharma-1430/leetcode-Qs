class Solution {
    public int bulbSwitch(int n) {
        int ans = 0;

        for (int i = 1; i * i <= n; i++) {
            ans++;
        }

        return ans;


        
        // boolean[] hash = new boolean[n + 1];

        // Arrays.fill(hash, true);

        // for (int count = 2; count <= n; count++) {
        //     for (int i = count; i <= n; i += count) {
        //         hash[i] = !hash[i];
        //     }
        // }

        // int ans = 0;

        // for (int i = 1; i <= n; i++) {
        //     if (hash[i]) {
        //         ans++;
        //     }
        // }

        // return ans;
    }
}