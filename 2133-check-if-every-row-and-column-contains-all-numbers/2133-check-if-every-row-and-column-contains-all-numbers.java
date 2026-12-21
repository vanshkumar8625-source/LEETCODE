class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix[0].length;
        for (int i = 0; i < matrix.length; i++) {
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int j = 0; j < matrix[0].length; j++) {
                map.put(matrix[i][j], map.getOrDefault(matrix[i][j], 0) + 1);
                if (map.get(matrix[i][j]) > 1) {
                    return false;
                }
            }
        }
        for (int j = 0; j < matrix.length; j++) {
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < matrix[0].length; i++) {
                map.put(matrix[i][j], map.getOrDefault(matrix[i][j], 0) + 1);
                if (map.get(matrix[i][j]) > 1) {
                    return false;
                }
            }
        }
        return true;
    }
}