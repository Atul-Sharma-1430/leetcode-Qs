class Solution {
    public int singleNumber(int[] nums) {
        Set<Integer> set = new HashSet<>();
        long sum = 0;

        for (int num : nums) {
            sum += num;
            set.add(num);
        }

        long sum1 = 0;

        for (int num : set) {
            sum1 += (long) num * 3;
        }

        return (int) ((sum1 - sum) / 2);
    }
}