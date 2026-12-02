class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int d[][] = new int[m + 1][n + 1];
        int max = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (matrix[i - 1][j - 1] == '1') {
                    d[i][j] = 1 + Math.min(d[i - 1][j],
                    Math.min(d[i][j - 1], d[i - 1][j - 1]));
                    max = Math.max(max, d[i][j]);
                }
            }
        }
        return max * max;
    }
}