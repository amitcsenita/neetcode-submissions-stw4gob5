public class Solution { 
   int minCostClimbingStairs(int[] cost) { 
       int numStairs = cost.length;
       int costToReachFromTwoStairsPrev = 0;
       int costToReachFromOneStairPrev = 0;
       
       for(int stair = 2; stair <= numStairs; stair++) { 
         int costToReachFromCurrentStair = Math.min(costToReachFromOneStairPrev + cost[stair-1],
                                                    costToReachFromTwoStairsPrev +cost[stair-2]);
         costToReachFromTwoStairsPrev = costToReachFromOneStairPrev;
         costToReachFromOneStairPrev = costToReachFromCurrentStair;
       } 
       return costToReachFromOneStairPrev;
        
   }
}