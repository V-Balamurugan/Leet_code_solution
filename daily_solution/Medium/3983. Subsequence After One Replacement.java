------------------(pre computed suffix array approach)---------------------------------------------------
class Solution {
    static boolean isSubsequence(String s, String t) {
        int i = 0;

        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (s.charAt(i) == t.charAt(j))
                i++;
        }

        return i == s.length();
    }

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        if (isSubsequence(s, t)) return true;

        int[] suffix = new int[n + 1];
        suffix[n] = m;

        int j = m - 1;

        // Match characters from right to left
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j))
                j--;

            suffix[i] = j;

            if (j >= 0)
                j--;
        }

        j = 0;

        // Check each possible replacement position
        for (int i = 0; i < n; i++) {

            if (j < suffix[i + 1])
                return true;

            while (j < m && s.charAt(i) != t.charAt(j))
                j++;

            if (j == m) return false;

            j++;
        }

        return false;
    }
}

------------------------------------(Two pointer approach)------------------------------------------------

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;
        int i=0, j=0;
        for(int k=0;k<m;k++){
            char ch=t.charAt(k);
            if(s.charAt(i)==(ch)) i++;
            i=Math.max(i, j+1);
            if(s.charAt(j)==(ch)) j++;
            if(i==n || j==n) return true;
        }
        return false;
    }
}
