class Solution {
    public long maxProduct(int[] nums) {
        final long M = 100_000L;

        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int num : nums) {
            long val = num;

            if (val >= max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }

            if (val <= min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }
        }

        long bestPairAbs = Math.max(
            Math.abs(max1 * max2),
            Math.max(Math.abs(min1 * min2), Math.abs(max1 * min1))
        );

        return bestPairAbs * M;
    }
}