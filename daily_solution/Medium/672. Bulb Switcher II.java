import java.util.*;

class Solution {
    static void zflip(int n, boolean bulb[]) {
        for (int i = 0; i < n; i++) {
            bulb[i] = !bulb[i];
        }
    }

    static void fsflip(int n, boolean bulb[], int s) {
        for (int i = s; i < n; i += 2) {
            bulb[i] = !bulb[i];
        }
    }

    static void tflip(int n, boolean bulb[]) {
        for (int i = 0; i < n; i += 3) {
            bulb[i] = !bulb[i];
        }
    }

    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < 16; i++) {
            boolean bulb[] = new boolean[n];
            Arrays.fill(bulb, true);

            int count = Integer.bitCount(i);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            if ((i & 1) != 0) {
                zflip(n, bulb);
            }

            if ((i & 2) != 0) {
                fsflip(n, bulb, 1);
            }

            if ((i & 4) != 0) {
                fsflip(n, bulb, 0);
            }

            if ((i & 8) != 0) {
                tflip(n, bulb);
            }

            set.add(Arrays.toString(bulb));
        }

        return set.size();
    }
}
