class Solution {
    public int climbStairs(int n) {
      int waysOneStepsBefore = 1;
      int waysTwoStepsBefore = 1;
      for (int i = 2; i <= n; i++) {
        int currentSteps = waysOneStepsBefore + waysTwoStepsBefore;
        waysTwoStepsBefore = waysOneStepsBefore;
        waysOneStepsBefore = currentSteps;
      }
      return waysOneStepsBefore;
    }
    
}
