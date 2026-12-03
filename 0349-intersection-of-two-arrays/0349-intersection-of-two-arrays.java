class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int left = 0;
        int right = 0;

        List<Integer> ans = new ArrayList<>();

        while (left < nums1.length && right < nums2.length) {
            if (nums1[left] == nums2[right]) {
                if (ans.contains(nums1[left])) {
                    left++;
                    right++;
                    continue;
                }
                ans.add(nums1[left]);
                left++;
                right++;
            } else if (nums1[left] < nums2[right]) {
                left++;
            } else {
                right++;
            }
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}