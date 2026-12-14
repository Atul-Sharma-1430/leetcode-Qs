class Solution {
    public long maxProduct(int[] nums) {

        long largest = 0;
        long secondLargest = 0;

        for (int i = 0; i < nums.length; i++) {

            if (Math.abs((long) nums[i]) > Math.abs(largest)) {
                secondLargest = largest;
                largest = nums[i];
            } else if (Math.abs((long) nums[i]) > Math.abs(secondLargest)) {
                secondLargest = nums[i];
            }
        }

        return Math.abs(largest * secondLargest) * 100000;
    }
}
