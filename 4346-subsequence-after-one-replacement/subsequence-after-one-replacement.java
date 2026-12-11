class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        // Check if s is already a subsequence of t (at most one replacement => zero is allowed)
        int i = 0, j = 0;
        while (i < m && j < n) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        if (i == m) {
            return true;
        }

        // pref[k]: earliest index in t available after matching s[0..k-1]
        int[] pref = new int[m + 1];
        pref[0] = 0;
        int tPos = 0;
        for (int k = 0; k < m; k++) {
            while (tPos < n && t.charAt(tPos) != s.charAt(k)) {
                tPos++;
            }
            if (tPos == n) {
                pref[k + 1] = n + 1;
            } else {
                pref[k + 1] = tPos + 1;
                tPos++;
            }
        }

        // suf[k]: latest index in t available before matching s[k..m-1]
        int[] suf = new int[m + 1];
        suf[m] = n - 1;
        int rPos = n - 1;
        for (int k = m - 1; k >= 0; k--) {
            while (rPos >= 0 && t.charAt(rPos) != s.charAt(k)) {
                rPos--;
            }
            if (rPos < 0) {
                suf[k] = -1;
            } else {
                suf[k] = rPos - 1;
                rPos--;
            }
        }

        // Try replacing character at index k in s
        for (int k = 0; k < m; k++) {
            if (pref[k] <= suf[k + 1]) {
                return true;
            }
        }

        return false;
    }
}