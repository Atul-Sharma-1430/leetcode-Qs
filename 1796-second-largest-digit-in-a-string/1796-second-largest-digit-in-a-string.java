class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int sLargest = Integer.MIN_VALUE;

        for (int i = 0; i < s.length(); i++) {
            if ((int) s.charAt(i) < 48 || (int) s.charAt(i) > 57) {
                continue;
            }

            if ((int) s.charAt(i) > largest) {
                sLargest = largest;
                largest = (int) s.charAt(i);
            } else if ((int) s.charAt(i) > sLargest && (int) s.charAt(i) != largest) {
                sLargest = (int) s.charAt(i);
            }
        }

        if (largest == Integer.MIN_VALUE || sLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return sLargest - 48;
    }
}