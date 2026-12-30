
class Solution {
    private static int INF = Integer.MAX_VALUE;

    private static int[][] directions = {
        {-1, 0}, {1,0}, {0, -1}, {0, 1}
    }; 
    public void islandsAndTreasure(int[][] grid) {
      Queue<int[]> bfsQueue = new ArrayDeque<>();
      
      for (int row = 0; row < grid.length; row++) {
         for (int col = 0; col < grid[0].length; col++) {
            if (grid[row][col] == 0) { 
              bfsQueue.offer(new int[] {row, col}); 
            }
         }
      }
      
      while (!bfsQueue.isEmpty()) {
         int[] cell = bfsQueue.poll();
         
         for (int[] direction: directions) {
            int neighborRow = cell[0] + direction[0];
            int neighborCol = cell[1] + direction[1];
            boolean isValidNeighbor = neighborRow >= 0 && neighborRow < grid.length
                                      && neighborCol >= 0 && neighborCol < grid[0].length;
            if (!isValidNeighbor) { 
              continue; 
            }
            
            if (grid[neighborRow][neighborCol] != INF) {
              continue;
            }
            grid[neighborRow][neighborCol] = grid[cell[0]][cell[1]] + 1;
            bfsQueue.offer(new int[]{neighborRow, neighborCol});
         }
      } 
        
    }
}