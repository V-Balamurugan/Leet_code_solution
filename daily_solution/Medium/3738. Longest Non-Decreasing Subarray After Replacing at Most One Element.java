class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prefix[]=new int[n];
        int suffix[]=new int[n];
        int count = 0;

        if(n>0){
            prefix[0]=1;
            suffix[n-1]=1;
            // Create prefix array
            for (int i = 1; i < n; i++) {
                prefix[i] = nums[i] >= nums[i - 1]
                            ? prefix[i - 1] + 1 : 1;
            }

            // Create suffix array
            for (int i = n - 2; i >= 0; i--) {
                suffix[i] = nums[i] <= nums[i + 1]
                            ? suffix[i + 1] + 1 : 1;
            }
        }

        for(int i=0;i<n;i++){
            int left = i > 0 ? prefix[i - 1] : 0;
            int right = i < n - 1 ? suffix[i + 1] : 0;

            // Without replacement
            count = Math.max(count, prefix[i]);

            // Without combining both sides
            count = Math.max(count, left + 1);
            count = Math.max(count, right + 1);

            // Combine both sides
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                count = Math.max(count, left + right + 1);
            }
        }
        return count;
    }
}
