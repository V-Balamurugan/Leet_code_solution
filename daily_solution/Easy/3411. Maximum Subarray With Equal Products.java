
class Solution {

    static int max(int[] arr) {
        int large = arr[0];

        for (int i : arr) {
            if (large < i)
                large = i;
        }

        return large;
    }

    static int min(int[] arr) {
        int small = arr[0];

        for (int i : arr) {
            if (small > i)
                small = i;
        }

        return small;
    }

    static int lcm(int[] arr) {
        int large = max(arr);
        int multiple = large;

        while (true) {
            int count = 0;

            for (int num : arr) {
                if (multiple % num == 0)
                    count++;
            }

            if (count == arr.length)
                return multiple;

            multiple += large;
        }
    }

    static int gcd(int[] arr) {
        int small = min(arr);

        while (small > 0) {
            boolean ok = true;

            for (int num : arr) {
                if (num % small != 0) {
                    ok = false;
                    break;
                }
            }

            if (ok)
                return small;

            small--;
        }

        return 1;
    }

    public int maxLength(int[] nums) {

        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                int len = j - i + 1;

                int[] arr = new int[len];

                long product = 1;

                for (int k = i; k <= j; k++) {
                    arr[k - i] = nums[k];
                    product *= nums[k];
                }

                long l = lcm(arr);
                long g = gcd(arr);

                if (l * g == product) {
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
