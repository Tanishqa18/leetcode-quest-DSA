
class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;

        int m = grid.length;
        int n = grid[0].length;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    for (int[] d : directions) {
                        int r = i + d[0];
                        int c = j + d[1];

                        if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == 0) {
                            perimeter++;
                        }
                    }
                }
            }
        }

        return perimeter;
    }
}
