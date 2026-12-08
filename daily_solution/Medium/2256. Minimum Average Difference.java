class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long left = 0;
        long right = 0;

        for (int num : nums) {
            right += num;
        }

        long min = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            left += nums[i];
            right -= nums[i];

            int lc = i + 1;
            int rc = n - i - 1;

            long leftAvg = left / lc;
            long rightAvg = rc == 0 ? 0 : right / rc;

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                result = i;
            }
        }

        return result;
    }
}
