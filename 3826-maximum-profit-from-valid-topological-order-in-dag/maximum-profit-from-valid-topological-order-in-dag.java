import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        long[] dp = new long[1 << n];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            long baseProfit = dp[mask];

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) {
                    continue;
                }
                if ((mask & prereqMask[v]) == prereqMask[v]) {
                    int nextMask = mask | (1 << v);
                    long candidate = baseProfit + (long) score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[fullMask];
    }
}