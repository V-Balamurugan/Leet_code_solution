class Solution {
    public int bulbSwitch(int n) {
        if (n == 0) return 0;
        if (n <= 3) return 1;
        int count = 0;
        for (long i = 1; i * i <= n; i++) {
            count++;
        }
        return count;
    }
}
