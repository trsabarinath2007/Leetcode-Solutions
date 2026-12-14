class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total=0;
        int curmax=0;
        int max=Integer.MIN_VALUE;
        int curmin=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
            curmax=Math.max(nums[i],curmax+nums[i]);
            max=Math.max(max,curmax);
            curmin=Math.min(nums[i],curmin+nums[i]);
            min=Math.min(min,curmin);
        }
        if(max<0){
            return max;
        }
        return Math.max(max,total-min);
    }
}