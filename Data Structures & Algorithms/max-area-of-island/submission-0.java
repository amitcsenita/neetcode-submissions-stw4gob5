class Solution {
   public int maxAreaOfIsland(int[][] grid) {
      int rows = grid.length;
      int cols = grid[0].length;

      boolean[][] visited = new boolean[rows][cols];
      
      
      int maxArea = 0;
      for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
          if (grid[i][j] == 1 && visited[i][j] == false) {
             int currentArea = traverseIsland(i, j, grid, visited);
             maxArea = Math.max(maxArea, currentArea);
          }
        }
      }
      return maxArea;
   }

   int traverseIsland(int row, int col, int[][]grid, boolean[][] visited) {
      visited[row][col] = true;
      int currentArea = 1;
      int[][] directions = {{-1, 0}, {1,0}, {0, -1}, {0, 1}};
      for (int[] direction : directions) {
         int neighborRow = row + direction[0];
         int neighborCol = col + direction[1];
         boolean isValidNeighbor = neighborRow >= 0 && neighborRow < grid.length && neighborCol >= 0 && neighborCol < grid[0].length; 
         if (isValidNeighbor && grid[neighborRow][neighborCol] == 1 && visited[neighborRow][neighborCol] == false) {
           currentArea += traverseIsland(neighborRow, neighborCol, grid, visited);
         } 
      }  
      return currentArea;
   }
}
