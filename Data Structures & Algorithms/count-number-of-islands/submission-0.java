class Solution {
   public int numIslands(char[][] grid) {
      int rows = grid.length;
      int cols = grid[0].length;

      boolean[][] visited = new boolean[rows][cols];

      int numIslands = 0;
      for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
          if (grid[i][j] == '1' && visited[i][j] == false) {
             traverseIsland(i, j, grid, visited);
             numIslands++;
          }
        }
      }
      return numIslands;
   }

   void traverseIsland(int row, int col, char[][]grid, boolean[][] visited) {
      visited[row][col] = true;
      int[][] directions = {{-1, 0}, {1,0}, {0, -1}, {0, 1}};
      for (int[] direction : directions) {
         int neighborRow = row + direction[0];
         int neighborCol = col + direction[1];
         boolean isValidNeighbor = neighborRow >= 0 && neighborRow < grid.length && neighborCol >= 0 && neighborCol < grid[0].length; 
         if (isValidNeighbor && grid[neighborRow][neighborCol] == '1' && visited[neighborRow][neighborCol] == false) {
           traverseIsland(neighborRow, neighborCol, grid, visited);
         } 
      }  
   }
}