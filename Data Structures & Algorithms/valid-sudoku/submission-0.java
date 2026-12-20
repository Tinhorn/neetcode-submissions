class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<Integer, Set<Character>> subDokus = new HashMap<>();
        int subDokuIndex = 0;

        for (int i = 0; i < 9; i++) { // row
            var row = new HashSet<Character>();
            rows.put(i, row);
            for (int j = 0; j < 9; j++) { // column
                var cell = board[i][j];

                if (cell == '.') {
                    continue;
                }
                subDokuIndex = (i / 3) * 3 + (j / 3);
                var col = cols.getOrDefault(j, new HashSet<Character>());
                var subDoku = subDokus.getOrDefault(subDokuIndex, new HashSet<Character>());

                if (row.contains(cell) || col.contains(cell) || subDoku.contains(cell)) {
                    return false;
                }

                row.add(board[i][j]);
                col.add(board[i][j]);
                subDoku.add(cell);

                cols.put(j, col);
                subDokus.put(subDokuIndex, subDoku);
            }
        }

        return true;
    }
}
