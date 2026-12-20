import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        return sumSubarrayMax(nums, n) - sumSubarrayMin(nums, n);
    }

    private long sumSubarrayMax(int[] nums, int n) {
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] <= cur) {
                int mid = stack.pop();
                int prevGreater = stack.isEmpty() ? -1 : stack.peek();
                long left = mid - prevGreater;
                long right = i - mid;
                total += (long) nums[mid] * left * right;
            }
            stack.push(i);
        }
        return total;
    }

    private long sumSubarrayMin(int[] nums, int n) {
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] >= cur) {
                int mid = stack.pop();
                int prevSmaller = stack.isEmpty() ? -1 : stack.peek();
                long left = mid - prevSmaller;
                long right = i - mid;
                total += (long) nums[mid] * left * right;
            }
            stack.push(i);
        }
        return total;
    }
}