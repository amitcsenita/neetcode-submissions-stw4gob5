class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        if (n == 2) return Math.max(nums[0], nums[1]);
        if (n==3) return Math.max(nums[1], Math.max(nums[0], nums[2]));
        int excludingLast = robHelper(nums, 0, n-2);
        int excludingFirst = robHelper(nums, 1, n-1);
        return Math.max(excludingLast, excludingFirst);
    }

    int robHelper(int[] nums, int start, int end) {
        int[] maxMoney = new int[nums.length];
        maxMoney[start] = nums[start];
        maxMoney[start+1] = Math.max(nums[start], nums[start+1]);

        for (int i=start+2; i <= end; i++) {
            maxMoney[i]= Math.max(nums[i] + maxMoney[i-2] , maxMoney[i-1]);
        }
        return maxMoney[end];
    }
}
