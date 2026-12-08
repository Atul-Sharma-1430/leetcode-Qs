class Solution {
    public int minimumAverageDifference(int[] nums) {
        if (nums.length == 1) {
            return 0;
        }

        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        long min = Long.MAX_VALUE;
        int ans = 0;
        long pfxSum = 0;

        for (int i = 0; i < nums.length; i++) {
            pfxSum += nums[i];
            total -= nums[i];

            long avg1 = pfxSum / (i + 1);
            long avg2 = 0;

            if (nums.length - i - 1 != 0) {
                avg2 = total / (nums.length - i - 1);
            }

            long diff = Math.abs(avg1 - avg2);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}