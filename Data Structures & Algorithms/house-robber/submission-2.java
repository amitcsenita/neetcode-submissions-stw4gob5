public class Solution {
   public int rob(int[] nums) {
       if (nums.length == 1) return nums[0];

       // maxMoneyRobbed[i] is the maximum money robbed till house i
       int maxRobbedTillPrevHouse = nums[0];
       int maxRobbedTillLastHouse = Math.max(nums[0], nums[1]);

       for (int house = 2; house < nums.length ; house++) {
          int maxRobbedTillCurrentHouse = Math.max(nums[house] + maxRobbedTillPrevHouse, maxRobbedTillLastHouse);
          maxRobbedTillPrevHouse = maxRobbedTillLastHouse;
          maxRobbedTillLastHouse = maxRobbedTillCurrentHouse;
       }
       return maxRobbedTillLastHouse;
   }

}