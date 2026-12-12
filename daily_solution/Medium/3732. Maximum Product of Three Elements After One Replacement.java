class Solution {
    public long maxProduct(int[] nums) {
        ArrayList<Integer> num = new ArrayList<>();

        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == 0) {
                continue;
            }
            num.add(nums[j]);
        }

        int n = num.size();

        if (n < 2) return 0;

        Collections.sort(num);

        long first = Math.abs((long) num.get(0) * num.get(1));

        long last = Math.abs((long) num.get(n-1) * num.get(n-2));

        long middle = Math.abs((long) num.get(0) * num.get(n-1));

        return Math.max(first, Math.max(last, middle)) * 100000L;
    }
}
