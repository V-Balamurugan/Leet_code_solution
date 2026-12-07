class Solution {
    public static int countChar(String str, char c) {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c)
                count++;
        }

        return count;
    }

    public int minimumBuckets(String hamsters) {
        int hc = countChar(hamsters, 'H');
        int sc = countChar(hamsters, '.');
        int n = hamsters.length();

        // Check whether every hamster can be fed
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {

                boolean left = i > 0 &&
                    hamsters.charAt(i - 1) == '.';

                boolean right = i + 1 < n &&
                    hamsters.charAt(i + 1) == '.';

                if (!left && !right)
                    return -1;
            }
        }

        // Reduce count for shared buckets
        for (int i = 0; i < n - 2; i++) {
            if (hamsters.charAt(i) == 'H' &&
                hamsters.charAt(i + 1) == '.' &&
                hamsters.charAt(i + 2) == 'H') {

                hc--;
                i += 2;
            }
        }

        if (hc > sc)
            return -1;

        return hc;
    }
}
