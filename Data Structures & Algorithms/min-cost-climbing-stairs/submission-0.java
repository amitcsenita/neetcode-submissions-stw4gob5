public class Solution { 
   int minCostClimbingStairs(int[] cost) { 
       int numStairs = cost.length;
       int[] costToReachStairs = new int[numStairs + 1];
       costToReachStairs[0] = 0;
       costToReachStairs[1] = 0;
       
       for(int stair = 2; stair <= numStairs; stair++) { 
         costToReachStairs[stair] = Math.min(costToReachStairs[stair-1]+cost[stair-1], costToReachStairs[stair-2]+cost[stair-2]);
       } 
       return costToReachStairs[numStairs];
        
   }
}