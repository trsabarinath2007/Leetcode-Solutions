import java.util.*;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. Expand digit run on s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand digit run on s2
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. s1 has unmatched wildcard chars left -> consume a letter from s2
        else if (diff > 0) {
            if (j < m && dfs(s1, s2, i, j + 1, diff - 1, memo)) {
                ans = true;
            }
        }
        // 4. s2 has unmatched wildcard chars left -> consume a letter from s1
        else if (diff < 0) {
            if (i < n && dfs(s1, s2, i + 1, j, diff + 1, memo)) {
                ans = true;
            }
        }
        // 5. Balanced -> letters must match
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)
                    && dfs(s1, s2, i + 1, j + 1, 0, memo)) {
                ans = true;
            }
        }

        return memo[i][j][offset] = ans;
    }
}