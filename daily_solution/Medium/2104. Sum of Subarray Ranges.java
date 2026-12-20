class Solution {
    public long subArrayRanges(int[] nums) {
        long result = 0;
        int n = nums.length;

        for(int i=0;i<n;i++){
            int min = nums[i];
            int max = nums[i];
            for(int j=i;j<n;j++){
                if(min>nums[j]) min = nums[j];
                if(max<nums[j]) max = nums[j];
                result+=max-min;
            }
        }
        return result;
    }
}
