class Solution {
    List<List<String>> allArrangements;
    List<String> currentBoard;
    Set<Integer> occupiedColumns;
    Set<Integer> occupiedMainDiagonals;
    Set<Integer> occupiedAntiDiagonals;



    public List<List<String>> solveNQueens(int n) {
       allArrangements = new ArrayList<>();
       currentBoard = new ArrayList<>();
       occupiedColumns = new HashSet<>();
       occupiedMainDiagonals = new HashSet<>();
       occupiedAntiDiagonals = new HashSet<>();
       findArrangements(0, n);
       return allArrangements;
    }

    void findArrangements(int currentRow, int n) {
        if (currentRow == n) {
           allArrangements.add(new ArrayList<>(currentBoard));  
        }

        for (int column = 0; column < n ; column++) {
            if (occupiedColumns.contains(column)) continue;
            if (occupiedMainDiagonals.contains(currentRow - column)) continue;
            if (occupiedAntiDiagonals.contains(currentRow + column)) continue;
            String rowArrangement = ".".repeat(column) + "Q" + ".".repeat(n - column - 1);
            currentBoard.add(rowArrangement);
            occupiedColumns.add(column);
            occupiedMainDiagonals.add(currentRow - column);
            occupiedAntiDiagonals.add(currentRow + column);
            findArrangements(currentRow+1, n);
            currentBoard.removeLast();
            occupiedColumns.remove(column);
            occupiedMainDiagonals.remove(currentRow - column);
            occupiedAntiDiagonals.remove(currentRow + column);    
        }

    }
}
