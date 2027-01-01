public class Solution {
   public int rob(int[] nums) {
       if (nums.length == 1) return nums[0];

       // maxMoneyRobbed[i] is the maximum money robbed till house i
       int[] maxMoneyRobbed = new int[nums.length];
       maxMoneyRobbed[0] = nums[0];
       maxMoneyRobbed[1] = Math.max(nums[0], nums[1]);

       for (int house = 2; house < nums.length ; house++) {
         maxMoneyRobbed[house] = Math.max(nums[house] + maxMoneyRobbed[house-2], maxMoneyRobbed[house-1]);
       }
       return maxMoneyRobbed[nums.length - 1];
   }

}