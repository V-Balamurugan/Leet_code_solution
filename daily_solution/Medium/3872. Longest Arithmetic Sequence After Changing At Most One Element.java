class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int l[]=new int[n];
        int r[]=new int[n];

        //precompute l and r array
        if(n>0) {
            l[0]=1;
            r[n-1]=1;
        }
        if(n>1){
            l[1]=2;
            r[n-2]=2;
        }

        for(int i=2;i<n;i++){
            int curr = nums[i]-nums[i-1];
            int pre = nums[i-1]-nums[i-2];
            if(curr == pre) l[i]=l[i-1]+1;
            else l[i]=2;
        }
        for(int i=n-3;i>=0;i--){
            int curr = nums[i+1]-nums[i];
            int pre = nums[i+2]-nums[i+1];
            if(curr == pre) r[i]=r[i+1]+1;
            else r[i]=2;
        }

        int max = 0;
        for (int i = 1; i < n - 1; i++) {
            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0)
                continue;
            int d = gap / 2;
            int left = 1;
            int right = 1;
            if (i >= 2 && nums[i - 1] - nums[i - 2] == d)
                left = l[i - 1];
            if (i + 2 < n && nums[i + 2] - nums[i + 1] == d)
                right = r[i + 1];
            max = Math.max(max, left + 1 + right);
        }
        for (int i = 0; i < n; i++) {
            max = Math.max(max, l[i]);
            if (i > 0)
                max = Math.max(max, l[i - 1] + 1);
            if (i < n - 1)
                max = Math.max(max, r[i + 1] + 1);
        }
        return max;



    }
}
