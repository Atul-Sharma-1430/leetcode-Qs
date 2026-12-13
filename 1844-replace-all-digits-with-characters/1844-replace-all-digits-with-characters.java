class Solution {
    public String replaceDigits(String s) {
        String ans = "";

        for (int i = 1; i < s.length(); i += 2) {
            int curr = s.charAt(i) - '0';
            char prev = s.charAt(i - 1);

            ans += prev;

            for (int j = 0; j < curr; j++) {
                prev++;
            }

            ans += prev;
        }

        if (s.length() % 2 != 0) {
            ans += s.charAt(s.length() - 1);
        }

        return ans;
    }
}