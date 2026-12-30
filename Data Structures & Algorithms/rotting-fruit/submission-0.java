class Solution { 
   private static final int[][] directions = { 
      {-1, 0}, {1, 0}, {0, -1}, {0, 1}
   };
   public int orangesRotting(int[][] grid) { 
     Queue<int[]>bfsQueue = new ArrayDeque<>();
     int freshCount = 0;

     for (int i = 0; i < grid.length; i++) { 
       for (int j = 0; j < grid[0].length; j++) { 
         if (grid[i][j] == 1) {
           freshCount++;
         } else if (grid[i][j] == 2) { 
             bfsQueue.offer(new int[] {i, j});
           }
       } 
     }
     if (freshCount == 0)  { 
        return 0;
     }
     if (freshCount > 0 && bfsQueue.isEmpty()) { 
        return -1;
     }
     int minutesElapsed = 0;
     while (!bfsQueue.isEmpty() && freshCount > 0) {
        int totalOrangesInCurrentLevel = bfsQueue.size();
        for (int orange = 0; orange < totalOrangesInCurrentLevel; orange++) { 
          int [] currentOrange = bfsQueue.poll();
          for (int [] direction: directions) { 
            int nextOrangeRow = currentOrange[0] + direction[0];
            int nextOrangeCol = currentOrange[1] + direction[1];
            
            boolean isValidOrange = nextOrangeRow >= 0 && nextOrangeRow < grid.length &&
                                    nextOrangeCol >= 0 && nextOrangeCol < grid[0].length;
            if (!isValidOrange || grid[nextOrangeRow][nextOrangeCol] != 1) { 
              continue;
            }
            grid[nextOrangeRow][nextOrangeCol] = 2;
            freshCount--;
            bfsQueue.offer(new int[] {nextOrangeRow, nextOrangeCol});
          }
        }
        minutesElapsed++;
     }
     return freshCount == 0 ? minutesElapsed : -1;
   }
}