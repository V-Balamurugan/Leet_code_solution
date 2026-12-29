class Solution {
    static int max(int a, int b, int c) {
        if (a > b && a > c) return Math.max(b, c);
        else if (b > c) return Math.max(a, c);
        else return Math.max(a, b);
    }

    public int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int n = piles.length;
        int result = 0;
        int j = n - 1;

        for (int i = 0; i < n; i += 3) {
            result += max(piles[i / 3], piles[j - 1], piles[j]);
            j -= 2;
        }

        return result;
    }
}
