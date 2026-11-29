package Algorithm.LeetCode.LeetCode_329_Longest_Increasing_Path_in_a_Matrix;

class Solution_MyOwn_TimeOut1 {
    int max;
    int m;
    int n;

    public int longestIncreasingPath(int[][] matrix) {
        max = 0;
        m = matrix.length;
        n = matrix[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                max = Math.max(max, dfs(matrix, i, j));
            }
        }

        return max;
    }

    private int dfs(int[][] matrix, int i, int j) {
        int distance = 0;

        int[][] directions = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        for (int[] d : directions) {
            int x = i + d[0];
            int y = j + d[1];

            if (x >= 0 && x < m && y >= 0 && y < n && matrix[x][y] > matrix[i][j]) {
                distance = Math.max(distance, dfs(matrix, x, y));
            }
        }

        return distance + 1;
    }
}