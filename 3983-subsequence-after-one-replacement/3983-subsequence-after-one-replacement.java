class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        int i0 = 0;
        int i1 = 0;
        int j = 0;

        while (i1 < m && j < n) {

            char c = t.charAt(j);

            if (s.charAt(i1) == c) {
                i1++;
            }

            i1 = Math.max(i1, i0 + 1);

            if (s.charAt(i0) == c) {
                i0++;
            }

            j++;
        }

        return i1 == m;




        // if (s.length() > t.length())
        //     return false;

        // for (int i = 0; i < s.length(); i++) {

        //     int left = 0;
        //     int right = 0;

        //     for (int j = 0; j < t.length(); j++) {
        //         if (left < i && s.charAt(left) == t.charAt(j)) {
        //             left++;
        //         }
        //     }

        //     for (int j = t.length() - 1; j >= 0; j--) {
        //         if (right < s.length() - i - 1 &&
        //             s.charAt(s.length() - 1 - right) == t.charAt(j)) {
        //             right++;
        //         }
        //     }

        //     if (left == i && right == s.length() - i - 1)
        //         return true;
        // }

        // return false;
    }
}