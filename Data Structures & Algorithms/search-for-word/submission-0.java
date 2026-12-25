class Solution {
    int rows, cols;
    Set<Pair<Integer, Integer>> hashSet ;

    public boolean exist(char[][] board, String word) {
        rows = board.length;
        cols = board[0].length;
        hashSet = new HashSet<>();

        for (int row = 0; row < rows; row++) {
           for (int col = 0; col < cols; col++) {
             if (dfs (board, row, col, word, 0)) {
                return true;
             }
           } 
        }
        return false;
    }

    public boolean dfs(char[][] board, int row, int col, String word, int index) {
        if (index == word.length()) {
            return true;
        }

        if (row < 0 || col < 0 || row >= rows || col >= cols) return false;

        if (board[row][col] != word.charAt(index)) return false;

        if (hashSet.contains(new Pair<>(row, col))) return false;

        hashSet.add(new Pair<>(row, col));

        boolean found = dfs(board, row, col+1, word, index+1) || dfs (board, row, col-1, word, index+1)
                        || dfs(board, row+1, col, word, index+1) || dfs (board, row-1, col, word, index+1);

        hashSet.remove(new Pair<>(row, col));
        return found;
    }
}
